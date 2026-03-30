package ec.edu.espoch.hospitalclinico;

public class Sistema {
    public boolean transaccionesCorrectas;

    public Sistema(boolean transaccionesCorrectas) {
        this.transaccionesCorrectas = transaccionesCorrectas;
    }

    public void registrarPaciente(Paciente p) {
        System.out.println("Paciente registrado: " + p.nombre);
    }

    public boolean verificarSeguro(Paciente p) {
        return p.tieneSeguro;
    }

    public boolean verificarDisponibilidadDoctor(Doctor d) {
        return d.disponible;
    }

    public void guardarTransaccion() {
        if (transaccionesCorrectas) {
            System.out.println("Transaccion guardada correctamente");
        } else {
            System.out.println("Error al guardar la transaccion");
        }
    }
}