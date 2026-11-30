package persistencia;

import dominio.Producto;
import excepciones.PersistenciaException;

public interface RepositorioProductos {
    void guardar(Producto p) throws PersistenciaException;
    boolean existe(String codigo) throws PersistenciaException;
    void actualizar(Producto p) throws PersistenciaException;      // nombre y precio (RF-05)
    void actualizarStock(String codigo, int nuevoStock) throws PersistenciaException;
    void darDeBaja(String codigo) throws PersistenciaException;    // RF-26
}