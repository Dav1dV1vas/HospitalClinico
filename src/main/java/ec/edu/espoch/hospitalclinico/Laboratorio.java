package ec.edu.espoch.hospitalclinico;

public class Laboratorio {
    public boolean equipoDisponible;
    public String resultado;

    public Laboratorio(boolean equipoDisponible, String resultado) {
        this.equipoDisponible = equipoDisponible;
        this.resultado = resultado;
    }

    public void procesarPrueba(boolean muestraCorrecta) {
        if (muestraCorrecta && equipoDisponible) {
            System.out.println("La prueba fue procesada correctamente");
        } else {
            System.out.println("No se pudo procesar la prueba");
        }
    }

    public void subirResultado() {
        System.out.println("Resultado subido al sistema: " + resultado);
    }
}