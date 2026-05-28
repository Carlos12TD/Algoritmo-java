/*
 * Programa principal - Lista Circular
 * Autores: Carlos Daniel Correa - Keiner Hernandez
 * Materia: Estructura de Datos
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ListaCircular lista = new ListaCircular();
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("========================================");
        System.out.println("   LISTA CIRCULAR - Estructura de Datos");
        System.out.println("   Carlos Daniel Correa - Keiner Hernandez");
        System.out.println("========================================");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Mostrar lista");
            System.out.println("4. Recorrido infinito (circular)");
            System.out.println("5. Contar nodos");
            System.out.println("0. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el dato a insertar: ");
                    int dato = sc.nextInt();
                    lista.insertar(dato);
                    System.out.println("Elemento insertado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el dato a eliminar: ");
                    int eliminar = sc.nextInt();
                    lista.eliminar(eliminar);
                    break;

                case 3:
                    lista.mostrar();
                    break;

                case 4:
                    System.out.print("Cuantas vueltas desea recorrer: ");
                    int vueltas = sc.nextInt();
                    lista.recorrerInfinito(vueltas);
                    break;

                case 5:
                    System.out.println("Total de nodos: " + lista.contarNodos());
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}