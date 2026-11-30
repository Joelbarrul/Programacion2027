import java.time.LocalDate;

public class inventarioMain {

    void main() {


        Mascotas[] tiendaAnimales = new Mascotas[4];
        Mascotas perro = new Perro("Terry", 4, LocalDate.now(), "sano", "Bulldog", false);
        tiendaAnimales[0] = perro;
        Mascotas Gato = new Gato("Schroddinger",2, LocalDate.now(), "sano",  "Naranja", false);
        tiendaAnimales[1] = Gato;
        Mascotas Loro = new Loro("")

        for(int i = 0; i < tiendaAnimales.length; i++) {
            if(tiendaAnimales[i] != null) {
                System.out.println(tiendaAnimales[i].muestra());
            }
        }
    }
}
