package persistencia;

import dominio.Medicamento;
import dominio.Producto;
import excepciones.DatoInvalidoException;
import excepciones.PersistenciaException;
import excepciones.ProductoNoEncontradoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class RepositorioProductosSQLite implements RepositorioProductos {

    // Decide el valor de la columna "tipo" según el producto
    private String tipoDe(Producto p) {
        if (p instanceof Medicamento) {
            return p.requiereReceta() ? "CONTROLADO" : "LIBRE";
        }
        return "CURACION";
    }

    private String normalizar(String codigo) {
        return codigo.trim().toUpperCase();
    }

    @Override
    public void guardar(Producto p) throws PersistenciaException {
        if (existe(p.getCodigo())) {
            throw new DatoInvalidoException("Ya existe un producto con el código " + p.getCodigo() + ".");
        }
        String sql = "INSERT INTO producto (codigo, nombre, precio, stock, tipo, lote, fecha_caducidad) "
                   + "VALUES (?,?,?,?,?,?,?)";
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, tipoDe(p));
            if (p instanceof Medicamento) {
                Medicamento m = (Medicamento) p;
                ps.setString(6, m.getLote());
                ps.setString(7, m.getFechaCaducidad().toString());
            } else {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo guardar el producto " + p.getCodigo(), e);
        }
    }

    @Override
    public boolean existe(String codigo) throws PersistenciaException {
        String sql = "SELECT 1 FROM producto WHERE codigo = ?";
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, normalizar(codigo));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo consultar el producto " + codigo, e);
        }
    }

    @Override
    public void actualizar(Producto p) throws PersistenciaException {
        String sql = "UPDATE producto SET nombre = ?, precio = ? WHERE codigo = ? AND activo = 1";
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setString(3, p.getCodigo());
            if (ps.executeUpdate() == 0) {
                throw new ProductoNoEncontradoException("No existe el producto " + p.getCodigo() + ".");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el producto " + p.getCodigo(), e);
        }
    }

    @Override
    public void actualizarStock(String codigo, int nuevoStock) throws PersistenciaException {
        String sql = "UPDATE producto SET stock = ? WHERE codigo = ? AND activo = 1";
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setString(2, normalizar(codigo));
            if (ps.executeUpdate() == 0) {
                throw new ProductoNoEncontradoException("No existe el producto " + codigo + ".");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el stock de " + codigo, e);
        }
    }

    @Override
    public void darDeBaja(String codigo) throws PersistenciaException {
        String sql = "UPDATE producto SET activo = 0 WHERE codigo = ? AND activo = 1";
        try (Connection c = ConexionBD.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, normalizar(codigo));
            if (ps.executeUpdate() == 0) {
                throw new ProductoNoEncontradoException("No existe el producto " + codigo + ".");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo dar de baja el producto " + codigo, e);
        }
    }
}