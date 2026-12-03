import java.time.LocalDate;

public class Gato extends Mascotas{

    private String color;
    private boolean peloLargo;
    private Mascotas animales;

    public Gato(String nombre, int edad, LocalDate fechaNacimiento,
                String estado, String color, boolean peloLargo) {
        super(nombre, edad, fechaNacimiento, estado);
        this.color = color;
        this.peloLargo = peloLargo;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("color='").append(color).append('\n');
        sb.append("peloLargo=").append(peloLargo);
        return sb.toString();
    }

    @Override
    public String muestra() {
            StringBuilder sa = new StringBuilder();
            sa.append(super.muestra());
            sa.append("Raza: ").append(this.color).append("\n");
            String s = this.peloLargo ? "SI" : "NO";
            sa.append("Pelo largo: ").append(this.peloLargo).append("\n");
            return  sa.toString();
    }

    @Override
    public String cumpleaños() {
        return "";
    }

    @Override
    public String morir() {
        return "";
    }

    @Override
    public String habla() {
        return "miau miau";
    }

    public Mascotas getanimales() {
        return this.animales;
    }
}
