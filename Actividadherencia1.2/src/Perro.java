import java.time.LocalDate;

public class Perro extends Mascotas {

    private String raza;
    private boolean pulgas;
    private Mascotas animales;

    public Perro(String nombre, int edad, LocalDate fechaNacimiento,
                 String estado, String raza, boolean pulgas) {
        super(nombre, edad, fechaNacimiento, estado);
        this.raza = raza;
        this.pulgas = false;
    }

    @Override
    public String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Raza: ").append(this.raza).append("\n");
        sb.append("Pulgas: ").append(this.pulgas).append("\n");
        return  sb.toString();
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
        return "wau wau";
    }

    public String raza() {
        return this.raza;
    }

    public void setPulgas(boolean pulgas) {
         this.pulgas = pulgas;
    }

    public Mascotas getanimales() {
        return this.animales;
    }
}
