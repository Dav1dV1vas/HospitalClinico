package ec.edu.espoch.hospitalclinico;

public class Farmacia {
    public int stockMedicina;

    public Farmacia(int stockMedicina) {
        this.stockMedicina = stockMedicina;
    }

    public boolean validarReceta(boolean recetaValida) {
        return recetaValida;
    }

    public void entregarMedicamento(int cantidad) {
        if (stockMedicina >= cantidad) {
            stockMedicina = stockMedicina - cantidad;
            System.out.println("Medicamento entregado. Cantidad: " + cantidad);
        } else {
            System.out.println("No hay suficiente stock");
        }
    }

    public void actualizarStock(int cantidad) {
        stockMedicina = stockMedicina + cantidad;
        System.out.println("Nuevo stock: " + stockMedicina);
    }
}