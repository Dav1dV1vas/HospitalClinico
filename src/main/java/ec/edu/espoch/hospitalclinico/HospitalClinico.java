package ec.edu.espoch.hospitalclinico;

public class HospitalClinico {

    public static void main(String[] args) {
        Paciente paciente1 = new Paciente("2200429070", "David Vivas", "Estable", "Gripe", true, false);
        Doctor doctor1 = new Doctor("Aylin Riera", true, "Medicina General");
        Cita cita1 = new Cita("", "", false);
        Laboratorio laboratorio1 = new Laboratorio(true, "Examen de sangre normal");
        Farmacia farmacia1 = new Farmacia(20);
        Administrador administrador1 = new Administrador("Ing Pedro");
        Sistema sistema1 = new Sistema(true);

        sistema1.registrarPaciente(paciente1);
        paciente1.mostrarDatos();

        if (sistema1.verificarDisponibilidadDoctor(doctor1)) {
            cita1.crearCita(paciente1, doctor1, "27/03/2026", "105:00");
            cita1.confirmarCita();
        } else {
            System.out.println("El doctor no esta disponible");
        }

        doctor1.revisarPaciente(paciente1);
        doctor1.asignarTratamiento(paciente1, "Paracetamol");
        laboratorio1.procesarPrueba(true);
        laboratorio1.subirResultado();
        doctor1.actualizarDiagnostico(paciente1, "Infeccion suave");

        if (farmacia1.validarReceta(true)) {
            farmacia1.entregarMedicamento(2);
        } else {
            System.out.println("La receta no sirve");
        }

        sistema1.guardarTransaccion();
        administrador1.generarReporte();
    }
}