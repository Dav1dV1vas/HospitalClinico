package ec.edu.espoch.hospitalclinico;

public class Paciente {
    public String registroMedico;
    public String nombre;
    public String estadoSalud;
    public String diagnostico;
    public boolean tieneSeguro;
    public boolean tieneAlergias;

    public Paciente(String registroMedico, String nombre, String estadoSalud, String diagnostico, boolean tieneSeguro, boolean tieneAlergias) {
        this.registroMedico = registroMedico;
        this.nombre = nombre;
        this.estadoSalud = estadoSalud;
        this.diagnostico = diagnostico;
        this.tieneSeguro = tieneSeguro;
        this.tieneAlergias = tieneAlergias;
    }

    public void mostrarDatos() {
        System.out.println("Registro medico: " + registroMedico);
        System.out.println("Nombre: " + nombre);
        System.out.println("Estado de salud: " + estadoSalud);
        System.out.println("Diagnostico: " + diagnostico);
        System.out.println("Tiene seguro: " + tieneSeguro);
        System.out.println("Tiene alergias: " + tieneAlergias);
    }

    public void actualizarEstadoSalud(String estado) {
        estadoSalud = estado;
    }

    public void actualizarDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
}