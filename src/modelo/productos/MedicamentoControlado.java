package modelo.productos;

public class MedicamentoControlado extends Medicamento {
    private boolean esAntibiotico;;

    public MedicamentoControlado(String nombre, double precio, int stock, boolean esAntibiotico) {
        super(nombre, precio, stock);
        this.esAntibiotico = esAntibiotico;
    }

    public boolean esAtibiotico() {
        return esAntibiotico;
    }
    public boolean requiereReceta() {
        return true;
    }
    
}