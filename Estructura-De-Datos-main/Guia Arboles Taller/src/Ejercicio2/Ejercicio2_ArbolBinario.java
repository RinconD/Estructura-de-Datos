package Ejercicio2;
public class Ejercicio2_ArbolBinario {
    static class NodoBinario {
        int dato;
        NodoBinario izquierda;
        NodoBinario derecha;

        public NodoBinario(int dato) {
            this.dato = dato;
            this.izquierda = null;
            this.derecha = null;
        }
    }
    static void preorden(NodoBinario nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preorden(nodo.izquierda);
            preorden(nodo.derecha);
        }
    }
    static void inorden(NodoBinario nodo) {
        if (nodo != null) {
            inorden(nodo.izquierda);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecha);
        }
    }

    static void postorden(NodoBinario nodo) {
        if (nodo != null) {
            postorden(nodo.izquierda);
            postorden(nodo.derecha);
            System.out.print(nodo.dato + " ");
        }
    }

    public static void main(String[] args) {
        NodoBinario raiz = new NodoBinario(192550);

        raiz.izquierda                 = new NodoBinario(191830);
        raiz.derecha                   = new NodoBinario(191070);
        raiz.izquierda.izquierda       = new NodoBinario(191820);
        raiz.izquierda.derecha         = new NodoBinario(191840);

        System.out.println("=== Recorridos del árbol binario ===\n");

        System.out.print("Preorden  → ");
        preorden(raiz);
        System.out.println();

        System.out.print("Inorden   → ");
        inorden(raiz);
        System.out.println();

        System.out.print("Postorden → ");
        postorden(raiz);
        System.out.println();
    }
}

/*
 *  PREGUNTAS DE ANÁLISIS
 *
 *  1. ¿Qué recorrido visita primero la raíz?
 *     El recorrido que visita primero la raíz es el recorrido preorden, 
 *     porque comienza mostrando el nodo principal y luego continúa con sus hijos izquierdo y derecho.
 *
 *  2. ¿Qué recorrido genera los datos ordenados en un BST?
 *     El recorrido que genera los datos ordenados en un árbol binario de búsqueda (BST) es el inorden, 
 *     ya que recorre primero el subárbol izquierdo, después la raíz y finalmente el subárbol derecho, 
 *     lo que hace que los valores aparezcan organizados de menor a mayor.
 *
 *  3. ¿Por qué los recorridos se implementan naturalmente con recursión?
 *     Los recorridos se implementan naturalmente con recursión 
 *     porque cada nodo del árbol puede verse como un árbol más pequeño. 
 *     La recursión permite recorrer automáticamente los subárboles izquierdo 
 *     y derecho repitiendo el mismo proceso hasta llegar a los nodos hoja.
 */
