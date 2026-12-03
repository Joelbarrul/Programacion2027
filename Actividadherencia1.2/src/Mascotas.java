import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Mascotas {

    private String nombre;
    private int edad;
    private LocalDate fechaNacimiento;
    private String estado;

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getEstado() {
        return estado;
    }

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    protected String muestra(){
        StringBuilder s = new StringBuilder();
        s.append("nombre: ").append(this.nombre).append("\n");
        s.append("edad: ").append(this.edad).append("\n");
        s.append("estado: ").append(this.estado).append("\n");
        s.append("Fecha nacimiento: ").append(this.fechaNacimiento.format(formatter)).append("\n");
        return s.toString();
    }

    public String cumpleaños() {
        String cumpleaños = "La mascota " + this.nombre + "celebra su cumpleaños"+ this.fechaNacimiento;
        this.estado = "feliz";
        return cumpleaños;
    }

    public String morir(){
        String morir = "La mascota " + this.nombre + "ha fallecido hoy "+ LocalDate.now();
        this.estado = "fallecido";
        return morir;
    }
    public abstract String habla();


    public Mascotas(String nombre, int edad, LocalDate fechaNacimiento, String estado) {
        this.nombre = nombre;
        this.edad = LocalDate.now().getYear() -  fechaNacimiento.getYear();
        this.fechaNacimiento = LocalDate.now();
        this.estado = estado;





    }
}
