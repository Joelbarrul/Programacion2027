import java.util.Scanner;


public class pruebaMenu {

    private String[] productos = {"Agua", "Refresco", "Bocadillo", "Patatas"};
    private double[] precios = {1.00, 1.50, 3.50, 2.00};
    private static double saldo = 10.00;
    private Scanner sc = new Scanner(System.in);

    void main() {
        int opcion;

        do {
            System.out.println("--- MAQUINA EXPENDEDORA---\n");
            System.out.println("1. Ver catalogo");
            System.out.println("2. Comprar Producto");
            System.out.println("3. Consultar saldo");
            System.out.println("4.Recargar saldo");
            System.out.println("5.Ver producto mas caro");
            System.out.println("6.Salir");
            System.out.println("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    verCatalogo();
                    break;
                case 2:
                    comprarProducto();
                    break;
                case 3:
                    consultarSaldo();
                    break;
                case 4:
                    recargarSaldo();
                    break;
                case 5:
                    productoMasCaro();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta, eliga una de las 6");
                    break;

            }

        } while (opcion != 0);
    }

    private void verCatalogo() { // sirve para todo lo que digan como : ver catalogo, mostrar notas, listar.

        System.out.println("\n--- CATALOGO ---");
        for (int i = 0; i < productos.length; i++) {
            System.out.println((i + 1) + ". " + productos[i] + " - " + precios[i] + "€");
        }

            }

            private void comprarProducto() { // nos lo pediran como : comprar producto, poner nota a alguien, borrar o reservar algo
            verCatalogo();
            System.out.println("productos : 1.Agua, 2.Refresco, 3.Bocadillo, 4.Patatas");
            System.out.println("Elige un producto: ");
            int elegir = sc.nextInt();
            if (elegir >= 1 && elegir <= productos.length) {
                int i = elegir - 1;

                if (saldo >= precios[i]) {
                    saldo = saldo - precios[i];
                    System.out.println("Operacion realizada con: " + productos[i]);
                } else {
                    System.out.println("No tienes el saldo suficiente");
                }
                } else {
                System.out.println("Numero fuera de rango");
            }

            }
            private void consultarSaldo() { // para consultar cualquier tipo de dato, ya sean saldos, numeros, etc.
                System.out.println("Tu saldo actual es: " +  saldo + "€");
    }

            private void recargarSaldo() { // recargar una variable suelta como saldos, puntos, presupuestos etc.
            System.out.println("¿Cuando dinero quieres introducir?: ");
            double cantidad = sc.nextDouble();
            sc.nextLine();

            if (cantidad > 0) {
                saldo += cantidad;
                System.out.println("Recarga exitosa. Tu nuevo saldo es: " + saldo + "€");
            } else {
                System.out.println("Error: la cantidad debe ser mayor que 0");
            }
    }

            private void productoMasCaro() { // Para buscar el producto mas caro, alto, ancho, mejor nota etc.
        int posMax = 0;

            for (int i = 0; i < precios.length; i++) {
                if (precios[i] > precios[posMax]) {
                    posMax = i;
                }
            }

            System.out.println("El mayor es: " + productos[posMax] + " de " + precios[posMax] + "€");




//               ELIGIENDO POR NÚMERO EN EL ARRAY

//                private void consultarPorNumero() {
//                    System.out.print("¿Qué número de producto quieres consultar? (1-" + productos.length + "): ");
//                    int num = sc.nextInt();
//                    sc.nextLine();
//
//                    if (num >= 1 && num <= productos.length) {
//                        int i = num - 1; // Índice real
//                        System.out.println("El producto " + productos[i] + " cuesta " + precios[i] + " €");
//                    } else {
//                        System.out.println("Ese número no existe.");
//                    }
//                }

//                ELIGIENDO POR NOMBRE EN EL ARRAY

//                private void consultarPorNombre() {
//                    System.out.print("Escribe el nombre del producto a consultar: ");
//                    String buscado = sc.nextLine();
//                    boolean encontrado = false;
//
//                    for (int i = 0; i < productos.length; i++) {
//                        if (productos[i].equalsIgnoreCase(buscado)) {
//                            System.out.println("Precio de " + productos[i] + ": " + precios[i] + " €");
//                            encontrado = true;
//                            break; // Cortamos el bucle porque ya lo hemos encontrado
//                        }
//                    }
//
//                    if (!encontrado) {
//                        System.out.println("No tenemos ese producto en la máquina.");
//                    }
//                }




    }
}


