package Ejercicio4;

public class Ejercicio4_BST_vs_Lista {

    static class NodoLista {
        int codigo;
        NodoLista siguiente;

        public NodoLista(int codigo) {
            this.codigo = codigo;
            this.siguiente = null;
        }
    }

    static class ListaEnlazada {
        NodoLista cabeza;

        /** Inserta al final de la lista */
        public void insertar(int codigo) {
            NodoLista nuevo = new NodoLista(codigo);
            if (cabeza == null) {
                cabeza = nuevo;
                return;
            }
            NodoLista actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }

        public boolean buscar(int codigo) {
            NodoLista actual = cabeza;
            while (actual != null) {
                if (actual.codigo == codigo) return true;
                actual = actual.siguiente;
            }
            return false;
        }

        /** Imprime todos los elementos */
        public void mostrar() {
            NodoLista actual = cabeza;
            while (actual != null) {
                System.out.print(actual.codigo);
                if (actual.siguiente != null) System.out.print(" → ");
                actual = actual.siguiente;
            }
            System.out.println();
        }
    }

    static class NodoBST {
        int codigo;
        NodoBST izquierda;
        NodoBST derecha;

        public NodoBST(int codigo) {
            this.codigo = codigo;
        }
    }

    static class ArbolBST {
        NodoBST raiz;

        public void insertar(int codigo) {
            raiz = insertarRec(raiz, codigo);
        }

        private NodoBST insertarRec(NodoBST nodo, int codigo) {
            if (nodo == null) return new NodoBST(codigo);
            if (codigo < nodo.codigo)
                nodo.izquierda = insertarRec(nodo.izquierda, codigo);
            else if (codigo > nodo.codigo)
                nodo.derecha = insertarRec(nodo.derecha, codigo);
            return nodo;
        }

        public boolean buscar(int codigo) {
            return buscarRec(raiz, codigo);
        }

        private boolean buscarRec(NodoBST nodo, int codigo) {
            if (nodo == null)         return false;        // no existe
            if (codigo == nodo.codigo) return true;        // encontrado
            if (codigo < nodo.codigo)
                return buscarRec(nodo.izquierda, codigo);  // ir a la izquierda
            return buscarRec(nodo.derecha, codigo);         // ir a la derecha
        }

        public void mostrarInorden(NodoBST nodo) {
            if (nodo != null) {
                mostrarInorden(nodo.izquierda);
                System.out.print(nodo.codigo + " ");
                mostrarInorden(nodo.derecha);
            }
        }
    }

    public static void main(String[] args) {

        int[] codigos = {192550, 191830, 191070, 191820, 191840, 190010, 193500};

        ListaEnlazada lista = new ListaEnlazada();
        for (int c : codigos) lista.insertar(c);

        System.out.println("=== LISTA ENLAZADA ===");
        System.out.print("Elementos: ");
        lista.mostrar();
        System.out.println("Buscar 191865: " + lista.buscar(191820));  // true
        System.out.println("Buscar 999999: " + lista.buscar(999999));  // false

        ArbolBST bst = new ArbolBST();
        for (int c : codigos) bst.insertar(c);

        System.out.println("\n=== ÁRBOL BINARIO DE BÚSQUEDA (BST) ===");
        System.out.print("Inorden (ordenado): ");
        bst.mostrarInorden(bst.raiz);
        System.out.println();
        System.out.println("Buscar 191820: " + bst.buscar(191820));  // true
        System.out.println("Buscar 999999: " + bst.buscar(999999));  // false
    }
}



Analisis:
 Análisis comparativo entre Lista Enlazada y Árbol Binario de Búsqueda (BST)

En un sistema de inventario donde se almacenan miles de productos, la estructura utilizada para guardar y consultar información influye directamente en el rendimiento del sistema. Cuando la cantidad de datos aumenta, estructuras como la lista enlazada pueden comenzar a presentar limitaciones, por lo que una alternativa común es utilizar un árbol binario de búsqueda (BST).

 Diferencias estructurales

Una lista enlazada organiza los elementos de forma secuencial, donde cada nodo almacena un dato y una referencia hacia el siguiente elemento. Esto significa que los datos se recorren uno tras otro hasta encontrar el elemento buscado.

Por otra parte, un árbol binario de búsqueda organiza los datos jerárquicamente. Cada nodo puede tener un hijo izquierdo y uno derecho, cumpliendo la regla de que los valores menores se ubican a la izquierda y los mayores a la derecha. Esta organización permite reducir considerablemente la cantidad de comparaciones necesarias.

 Forma de búsqueda

En una lista enlazada, la búsqueda comienza desde el primer nodo y avanza secuencialmente hasta encontrar el dato o llegar al final.

En un BST, la búsqueda inicia desde la raíz. Si el valor buscado es menor, se continúa por la izquierda; si es mayor, se continúa por la derecha. Gracias a esto, no es necesario recorrer todos los elementos.

Comparación entre estructuras

| Criterio             | Lista enlazada                    | Árbol binario de búsqueda               |
| -------------------- | --------------------------------- | --------------------------------------- |
| Organización         | Secuencial                        | Jerárquica                              |
| Forma de búsqueda    | Recorrido nodo por nodo           | Comparaciones hacia izquierda o derecha |
| Complejidad promedio | O(n)                              | O(log n)                                |
| Uso de memoria       | Menor cantidad de referencias     | Mayor cantidad de referencias por nodo  |
| Inserción            | Sencilla, especialmente al inicio | Depende de mantener el orden del árbol  |

 Complejidad temporal promedio

La lista enlazada tiene complejidad promedio O(n) debido a que, en muchos casos, es necesario recorrer gran parte de la estructura para encontrar un elemento.

El BST puede aproximarse a O(log n) porque cada comparación permite descartar aproximadamente la mitad de las posibilidades restantes, reduciendo significativamente el número de operaciones necesarias.

 Ventajas y desventajas

 Lista enlazada

Ventajas:

* Implementación sencilla.
* Inserciones y eliminaciones fáciles.
* Menor estructura adicional.

Desventajas:

* Búsquedas lentas cuando la cantidad de datos aumenta.
* No mantiene los elementos ordenados automáticamente.

 Árbol binario de búsqueda

Ventajas:

* Búsquedas más rápidas.
* Mantiene una organización lógica de los datos.
* Permite obtener datos ordenados fácilmente mediante recorrido inorden.

Desventajas:

* Mayor complejidad de implementación.
* Puede perder eficiencia si se desbalancea.

 Preguntas de reflexión

 ¿Qué ocurre si el árbol binario de búsqueda se desbalancea?

Si el árbol se desbalancea, puede convertirse prácticamente en una estructura lineal similar a una lista enlazada. En ese caso, la complejidad de búsqueda deja de ser O(log n) y pasa a O(n).

 ¿Por qué un BST puede acercarse a O(log n)?

Porque en cada comparación reduce el espacio de búsqueda aproximadamente a la mitad, permitiendo llegar al elemento deseado con menos pasos.

 ¿En qué casos una lista enlazada puede ser suficiente o más simple?

Las listas enlazadas siguen siendo útiles cuando se manejan pocos datos, cuando las búsquedas son poco frecuentes o cuando las inserciones y eliminaciones ocurren constantemente y se busca una implementación más sencilla.
