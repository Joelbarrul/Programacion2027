import java.time.LocalDate;

public class Loro extends Aves{

    private String origen;
    private String habla;
    private boolean saluda;
    private Mascotas animales;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString()).append("\n");
        sb.append("origen: ").append(origen).append("\n");
        sb.append("habla: ").append(habla).append("\n");
        sb.append("saluda: ").append(saluda).append("\n");
        return sb.toString();
    }

    public String saluda() {
        return this.saluda ? "hola!!!" : "Grrr";
    }

    @Override
    public String muestra() {
        return this.toString();
    }
    @Override
    public String volar() {
        return getVuela() ? getNombre() + "está volando " : getNombre() + "no puede volar";
    }

    @Override
    public String cumpleaños() {
        return "cumpleaños de " + getNombre() + ": " + getFechaNacimiento();
    }

    @Override
    public String morir() {
        return getNombre() + "ha muerto";
    }

    @Override
    public String habla() {
        return saluda();
    }

    public String getOrigen() {
        return this.origen;
    }

    public String getHabla() {
        return this.habla;
    }

    public Mascotas getanimales() {
        return this.animales;
    }

    public Loro(String nombre, int edad, LocalDate fechaNacimiento, String estado, String pico,
                boolean vuela, String origen, String habla, boolean saluda) {
        super(nombre, edad, fechaNacimiento, estado, pico, vuela);
        this.habla = habla;
        this.origen = origen;
        this.saluda = saluda;



    }
}
