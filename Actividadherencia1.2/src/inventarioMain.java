import java.time.LocalDate;

public class inventarioMain {

    void main() {


        Mascotas[] tiendaAnimales = new Mascotas[4];
        Mascotas perro = new Perro("Terry", 4, LocalDate.now(), "sano", "Bulldog", false);
        tiendaAnimales[0] = perro;
        Mascotas Gato = new Gato("Schroddinger",2, LocalDate.now(), "sano",  "Naranja", false);
        tiendaAnimales[1] = Gato;
        Mascotas Loro = new Loro("Kiki", 1, LocalDate.now(), "sano", "curvo", true, "Amazonas", "Si", true);
        tiendaAnimales[2] = Loro;
        Mascotas Canario = new Canario("Kiko", 3, LocalDate.now(), "sano", "curvo", false, "Rojo", true);
        tiendaAnimales[3] = Canario;

        for(int i = 0; i < tiendaAnimales.length; i++) {
            if(tiendaAnimales[i] != null) {
                System.out.println(tiendaAnimales[i].muestra());
            }
        }
    }
}
