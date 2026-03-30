package ec.edu.espoch.hospitalclinico;

public class Doctor {
    public String nombre;
    public boolean disponible;
    public String especialidad;

    public Doctor(String nombre, boolean disponible, String especialidad) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.especialidad = especialidad;
    }

    public void revisarPaciente(Paciente p) {
        System.out.println("El doctor " + nombre + " revisa al paciente " + p.nombre);
    }

    public void asignarTratamiento(Paciente p, String tratamiento) {
        System.out.println("Tratamiento asignado a " + p.nombre + ": " + tratamiento);
    }

    public void actualizarDiagnostico(Paciente p, String resultado) {
        p.actualizarDiagnostico(resultado);
        System.out.println("Diagnostico actualizado para " + p.nombre + ": " + resultado);
    }
}