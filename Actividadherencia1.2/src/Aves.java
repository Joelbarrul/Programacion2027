import java.time.LocalDate;

public  abstract class Aves extends Mascotas{

    private String pico;
    private boolean vuela;

    public String getPico() {
        return this.pico;
    }

    public boolean getVuela() {
        return this.vuela;
    }

    public abstract String volar();

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("pico: ").append(pico).append("\n");
        sb.append("vuela: ").append(vuela);
        return sb.toString();
    }

    public Aves(String nombre, int edad, LocalDate fechaNacimiento,
                String estado, String pico, boolean vuela) {
        super(nombre, edad, fechaNacimiento, estado);
        this.pico = pico;
        this.vuela = vuela;


    }
}
