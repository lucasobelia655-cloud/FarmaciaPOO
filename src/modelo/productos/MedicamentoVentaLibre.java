package modelo.productos;

public class MedicamentoVentaLibre extends Medicamento {
    public MedicamentoVentaLibre(String nombre, double precio, int stock) {
        super(nombre, precio, stock);
    }

    public boolean requiereReceta() {
        return false;
    }
}