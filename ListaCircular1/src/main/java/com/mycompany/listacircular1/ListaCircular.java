/*
 * Clase ListaCircular
 * Autores: Carlos Daniel Correa - Keiner Hernandez
 * Materia: Estructura de Datos
 */

public class ListaCircular {

    Nodo cabeza; // primer nodo de la lista

    // Constructor - la lista empieza vacia
    public ListaCircular() {
        cabeza = null;
    }

    // Metodo para insertar un elemento al final
    public void insertar(int dato) {
        Nodo nuevo = new Nodo(dato);

        // Si la lista esta vacia, el nodo apunta a si mismo
        if (cabeza == null) {
            cabeza = nuevo;
            nuevo.siguiente = cabeza; // referencia circular
        } else {
            // Recorrer hasta el ultimo nodo
            Nodo temp = cabeza;
            while (temp.siguiente != cabeza) {
                temp = temp.siguiente;
            }
            // El ultimo apunta al nuevo y el nuevo apunta a la cabeza
            temp.siguiente = nuevo;
            nuevo.siguiente = cabeza;
        }
    }

    // Metodo para eliminar un elemento
    public void eliminar(int dato) {
        if (cabeza == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        Nodo actual = cabeza;
        Nodo anterior = null;

        // Buscar el nodo con el dato
        do {
            if (actual.dato == dato) {
                    //- es el unico nodo
                if (actual == cabeza && actual.siguiente == cabeza) {
                    cabeza = null;
                }
                //es la cabeza pero hay mas nodos
                else if (actual == cabeza) {
                    // Buscar el ultimo nodo para actualizar su referencia
                    Nodo ultimo = cabeza;
                    while (ultimo.siguiente != cabeza) {
                        ultimo = ultimo.siguiente;
                    }
                    cabeza = cabeza.siguiente;
                    ultimo.siguiente = cabeza;
                }
                // es un nodo en medio o al final
                else {
                    anterior.siguiente = actual.siguiente;
                }
                System.out.println("Elemento " + dato + " eliminado.");
                return;
            }
            anterior = actual;
            actual = actual.siguiente;
        } while (actual != cabeza);

        System.out.println("Elemento no encontrado.");
    }

    // Metodo para mostrar la lista una vez completa
    public void mostrar() {
        if (cabeza == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        Nodo temp = cabeza;
        System.out.print("Lista circular: ");
        do {
            System.out.print(temp.dato + " -> ");
            temp = temp.siguiente;
        } while (temp != cabeza);

        System.out.println("(vuelve a " + cabeza.dato + ")");
    }

    // Metodo para recorrer de forma INFINITA un numero de vueltas
    public void recorrerInfinito(int vueltas) {
        if (cabeza == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        System.out.println("\n--- Recorrido infinito por " + vueltas + " vueltas ---");

        Nodo temp = cabeza;
        int contadorVueltas = 0;
        int contadorInicio = 0;

        // Contar cuantos nodos hay
        int totalNodos = contarNodos();

        // Recorrer (vueltas * totalNodos) pasos
        int totalPasos = vueltas * totalNodos;

        for (int i = 0; i < totalPasos; i++) {
            if (temp == cabeza) {
                contadorInicio++;
                System.out.println("\n[Vuelta " + contadorInicio + "]");
            }
            System.out.print(temp.dato + " ");
            temp = temp.siguiente;
        }
        System.out.println("\n--- Fin del recorrido ---");
    }

    // Metodo auxiliar para contar nodos
    public int contarNodos() {
        if (cabeza == null) return 0;

        int contador = 0;
        Nodo temp = cabeza;
        do {
            contador++;
            temp = temp.siguiente;
        } while (temp != cabeza);

        return contador;
    }
}