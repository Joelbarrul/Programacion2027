import java.time.LocalDate;

public abstract class Loro extends Aves{

    private String origen;
    private String habla;
    private String saluda;
    private Mascotas animales;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("origen=").append(origen).append('\n');
        sb.append(" habla=").append(habla);
        return sb.toString();
    }

    public String saluda() {
        return this.saluda;
    }

    public String muestra() {
        return super.toString() + this.toString();
    }

    public String volar() {
        return super.toString()+ this.toString();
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
                boolean vuela, String origen, String habla, String saluda) {
        super(nombre, edad, fechaNacimiento, estado, pico, vuela);
        this.habla = habla;
        this.origen = origen;
        this.saluda = saluda;



    }
}
