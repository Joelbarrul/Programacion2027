import java.time.LocalDate;

public abstract class Canario extends Aves {

    private String color;
    private boolean canta;
    protected Mascotas animales;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("color=").append(color).append('\n');
        sb.append("canta=").append(canta);
        return sb.toString();
    }

    public String getColor() {
        return color;
    }

    public boolean getCanta() {
        return canta;
    }

    public String muestra() {
        return super.toString() + this.toString();
    }

    public String habla() {
        return super.toString() + this.toString();
    }

    public String volar() {
        return super.toString() + this.toString();
    }

    public Mascotas getanimales() {
        return this.animales;
    }

    public Canario(String nombre, int edad, LocalDate fechaNacimiento, String estado, String pico,
                   boolean vuela, String color, boolean canta) {
        super(nombre, edad, fechaNacimiento, estado, pico, vuela);
        this.canta = canta;
        this.color = color;



    }
}
