import java.time.LocalDate;
import java.util.Scanner;
public class inventarioMain {

    private Mascotas[] animales = new Mascotas[4];

    private Scanner sc = new Scanner(System.in);



    void main() {
        int opcion;

        do {
            System.out.println("\n--- TIENDA DE MASCOTAS ---");
            System.out.println("1. Mostrar lista (tipo y nombre)");
            System.out.println("2. Mostrar datos de un animal concreto");
            System.out.println("3. Mostrar todos los animales");
            System.out.println("4. Insertar animal");
            System.out.println("5. Eliminar animal");
            System.out.println("6. Vaciar inventario");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarListaSimple();
                    break;
                case 2:
                    mostrarUnAnimal();
                    break;
                case 3:
                    mostrarTodos();
                    break;
                case 4:
                    insertarAnimal();
                    break;
                case 5:
                    eliminarAnimal();
                    break;
                case 6:
                    vaciarInventario();
                    break;
                case 0:
                    System.out.println("Opcion incorrecta.");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
                    break;
            }

        } while (opcion != 0);


    }
    private void vaciarInventario() {
        for (int i = 0; i < animales.length; i++) {
            animales[i] = null;
        }
        System.out.println("Inventario vaciado");
    }

    private void mostrarTodos() {
        for (int i = 0; i < animales.length; i++) {
            if (animales[i] != null) {
                System.out.println(animales[i].muestra());
                System.out.println("-----------");
            }
        }
    }

    private void insertarAnimal() {
        for (int i = 0; i < animales.length; i++) {
            if (animales[i] == null) {

                System.out.println("¿Qué animal quieres añadir? (1.Perro, 2.Gato, 3.Loro, 4.Canario): ");
                int tipo = sc.nextInt();
                sc.nextLine();

                System.out.println("Nombre: ");
                String nombre = sc.nextLine();

                System.out.println("edad: ");
                int edad = sc.nextInt();
                sc.nextLine();

                LocalDate fechaNacimiento = LocalDate.now();

                System.out.println("estado: ");
                String estado = sc.nextLine();

                if (tipo == 1) {
                    System.out.println("Raza: ");
                    String raza = sc.nextLine();

                    System.out.println("¿Tiene pulgas? (true/false): ");
                    boolean pulgas = sc.nextBoolean();
                    sc.nextLine();

                    animales[i] = new Perro(nombre,edad,fechaNacimiento,estado,raza,pulgas);

                } else if (tipo == 2) {
                    System.out.println("Color: ");
                    String color = sc.nextLine();

                    System.out.println("¿Tiene pelo largo? (true/false): ");
                    boolean peloLargo = sc.nextBoolean();
                    sc.nextLine();

                    animales[i] = new Gato(nombre,edad,fechaNacimiento,estado,color,peloLargo);
                }

                 else if (tipo == 3) {
                    System.out.println("Origen: ");
                    String origen = sc.nextLine();

                    System.out.println("Pico: ");
                    String pico = sc.nextLine();

                    System.out.println("¿Puede volar? (true/false): ");
                    boolean volar = sc.nextBoolean();
                    sc.nextLine();

                    System.out.println("¿Puede hablar? (Si/No): ");
                    String hablar = sc.nextLine();

                    System.out.println("¿Puede Saludar? (true/false): ");
                    boolean Saludar = sc.nextBoolean();
                    sc.nextLine();

                    animales[i] = new Loro(nombre,edad,fechaNacimiento,estado,pico,volar,origen,hablar,Saludar);

                } else if (tipo == 4) {
                    System.out.println("color: ");
                    String color = sc.nextLine();


                    System.out.println("Pico: ");
                    String pico = sc.nextLine();


                    System.out.println("canta: ");
                    boolean cantar = sc.nextBoolean();
                    sc.nextLine();

                    System.out.println("¿Puede volar? (true/false): ");
                    boolean volar = sc.nextBoolean();
                    sc.nextLine();

                    animales[i] = new Canario(nombre,edad,fechaNacimiento,estado,pico,volar,color,cantar);
                }

                 else {
                     System.out.println("tipo no válido");
                }

                System.out.println("Animal añadido. ");
                return;
            }
        }
        System.out.println("El inventario esta lleno.");
    }

    private void mostrarUnAnimal() {
        System.out.println("Escribe el nombre de un animal: ");
        String nombreBuscado = sc.nextLine();

        for (int i = 0; i < animales.length; i++) {
            if (animales[i] != null && animales[i].getNombre().equalsIgnoreCase(nombreBuscado)) {
                System.out.println(animales[i].muestra());
                return;
            }
        }
        System.out.println("No existe ningun animal llamado " + nombreBuscado);
    }

    private void mostrarListaSimple() {
        for (int i = 0; i < animales.length; i++) {
            if(animales[i] != null) {
                String tipo = animales[i].getClass().getSimpleName();
                System.out.println(tipo + " - " + animales[i].getNombre());
            }
        }
    }

    private void eliminarAnimal() {
        System.out.println("Nombre del animal a eliminar: ");
        String nombreBorrar = sc.nextLine();

        for (int i = 0; i < animales.length; i++) {
            if (animales[i] != null && animales[i].getNombre().equalsIgnoreCase(nombreBorrar)) {
                animales[i] = null;
                System.out.println(nombreBorrar + "eliminado \n" );
                return;
            }
        }
        System.out.println("No se encontro a " + nombreBorrar);
    }
}


//
//        Mascotas[] tiendaAnimales = new Mascotas[4];
//        Mascotas perro = new Perro("Terry", 4, LocalDate.now(), "sano", "Bulldog", false);
//        tiendaAnimales[0] = perro;
//        Mascotas Gato = new Gato("Schroddinger",2, LocalDate.now(), "sano",  "Naranja", false);
//        tiendaAnimales[1] = Gato;
//        Mascotas Loro = new Loro("Kiki", 1, LocalDate.now(), "sano", "curvo", true, "Amazonas", "Si", true);
//        tiendaAnimales[2] = Loro;
//        Mascotas Canario = new Canario("Kiko", 3, LocalDate.now(), "sano", "curvo", false, "Rojo", true);
//        tiendaAnimales[3] = Canario;
//
//        for(int i = 0; i < tiendaAnimales.length; i++) {
//            if(tiendaAnimales[i] != null) {
//                System.out.println(tiendaAnimales[i].muestra());
//            }
//        }
