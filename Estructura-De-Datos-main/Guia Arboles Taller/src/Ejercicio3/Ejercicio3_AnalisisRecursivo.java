package Ejercicio3;

public class Ejercicio3_AnalisisRecursivo {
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

    static int contarNodos(NodoBinario nodo) {
        if (nodo == null) {
            return 0;               // caso base: árbol vacío
        }
        return 1 + contarNodos(nodo.izquierda) + contarNodos(nodo.derecha);
    }

    static int altura(NodoBinario nodo) {
        if (nodo == null) {
            return -1;              // caso base: árbol vacío
        }
        int altIzq = altura(nodo.izquierda);
        int altDer = altura(nodo.derecha);
        return 1 + Math.max(altIzq, altDer);
    }

    public static void main(String[] args) {
        NodoBinario raiz = new NodoBinario(192550);

        raiz.izquierda                 = new NodoBinario(191830);
        raiz.derecha                   = new NodoBinario(191070);
        raiz.izquierda.izquierda       = new NodoBinario(191820);
        raiz.izquierda.derecha         = new NodoBinario(191840);

        // Mostrar resultados
        System.out.println("=== Análisis recursivo del árbol binario ===\n");
        System.out.println("Cantidad de nodos : " + contarNodos(raiz));
        System.out.println("Altura del árbol  : " + altura(raiz));
    }
}

/*
 *  PREGUNTAS DE ANÁLISIS
 *
 *  1. ¿Qué ocurre cuando el nodo es null?
 *     Cuando el nodo es null, la función llega al caso base y termina esa rama de la recursión. 
 *      Esto evita que el programa siga buscando nodos inexistentes y permite regresar los resultados acumulados.
 *
 *  2. ¿Por qué la recursión simplifica el procesamiento de árboles?
 *     La recursión simplifica el procesamiento de árboles 
 *     porque cada nodo puede tratarse de la misma manera: 
 *     procesar el nodo actual y aplicar el mismo procedimiento a sus hijos. 
 *     Esto evita usar estructuras adicionales o lógica más compleja para recorrer el árbol.
 *
 *  3. ¿Qué complejidad temporal tienen estas funciones?
 *     Ambas funciones tienen complejidad temporal O(n), 
*      porque en el peor caso necesitan visitar cada nodo del árbol una sola vez 
*      para realizar el conteo o calcular la altura.
* ============================================================
*/
