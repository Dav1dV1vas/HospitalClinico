package ec.edu.espoch.hospitalclinico;

public class Administrador {
    public String nombre;

    public Administrador(String nombre) {
        this.nombre = nombre;
    }

    public void generarReporte() {
        System.out.println("El administrador " + nombre + " genero el reporte diario");
    }
}