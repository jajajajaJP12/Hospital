public class Paciente {

    String nombre;
    String sintoma;
    int gravedad;

    public Paciente(String nombre, String sintoma, int gravedad) {
        this.nombre = nombre;
        this.sintoma = sintoma;
        this.gravedad = gravedad;
    }

    @Override
    public String toString() {
        return nombre + " (" + sintoma + ") - gravedad " + gravedad;
    }
}