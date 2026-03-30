package ec.edu.espoch.hospitalclinico;

public class Cita {
    public String fecha;
    public String hora;
    public boolean confirmada;

    public Cita(String fecha, String hora, boolean confirmada) {
        this.fecha = fecha;
        this.hora = hora;
        this.confirmada = confirmada;
    }

    public void crearCita(Paciente p, Doctor d, String fecha, String hora) {
        this.fecha = fecha;
        this.hora = hora;
        this.confirmada = false;
        System.out.println("Cita creada para el paciente " + p.nombre + " con el doctor " + d.nombre + " en la fecha " + fecha + " a las " + hora);
    }

    public void confirmarCita() {
        confirmada = true;
        System.out.println("Cita confirmada");
    }

    public void cancelarCita() {
        confirmada = false;
        System.out.println("Cita cancelada");
    }
}