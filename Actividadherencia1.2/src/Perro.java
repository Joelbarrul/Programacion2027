import java.time.LocalDate;

public class Perro extends Mascotas {

    private String raza;
    private boolean pulgas;
    private Mascotas animales;

    public Perro(String nombre, int edad, LocalDate fechaNacimiento,
                 String estado, String raza, boolean pulgas) {
        super(nombre, edad, fechaNacimiento, estado);
        this.raza = raza;
        this.pulgas = pulgas;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("raza='").append(raza).append('\n');
        sb.append(", pulgas=").append(pulgas);
        return sb.toString();
    }

    @Override
    public String muestra() {
        return super.toString() + this.toString();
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
        return super.toString() + this.toString();
    }

    public String raza() {
        return this.raza;
    }

    public boolean pulgas() {
        return this.pulgas;
    }

    public Mascotas getanimales() {
        return this.animales;
    }
}
