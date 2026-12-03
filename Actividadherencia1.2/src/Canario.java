import java.time.LocalDate;

// 1. Quitamos "abstract" de aquí
public class Canario extends Aves {

    private String color;
    private boolean canta;

    public Canario(String nombre, int edad, LocalDate fechaNacimiento, String estado, String pico,
                   boolean vuela, String color, boolean canta) {
        super(nombre, edad, fechaNacimiento, estado, pico, vuela);
        this.canta = canta;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public boolean getCanta() {
        return canta;
    }

    @Override
    public String muestra() {
        return this.toString();
    }

    @Override
    public String cumpleaños() {
        return "Cumpleaños de " + getNombre() + ": " + getFechaNacimiento();
    }

    @Override
    public String morir() {
        return getNombre() + " ha muerto";
    }

    // 2. Corregido: Canario no tiene "saluda", devolvemos su sonido propio
    @Override
    public String habla() {
        return canta ? getNombre() + " está cantando: ¡Pío, pío!" : getNombre() + " hace pío";
    }

    @Override
    public String volar() {
        return getVuela() ? getNombre() + " está volando" : getNombre() + " no puede volar";
    }
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString()).append("\n");
        sb.append("color: ").append(color).append("\n");
        sb.append("canta: ").append(canta);
        return sb.toString();
    }

}
