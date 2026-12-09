class Nodo {
    // TODO 1: atributo que guarda el valor entero del nodo

    // TODO 2: referencias al hijo izquierdo y derecho del nodo


    // Constructor que inicializa el nodo con un valor
    public Nodo(int valor) {
        // TODO 3: asignar el valor recibido al atributo 'valor'

        // TODO 4: inicializar los hijos izquierdo y derecho como 'null'
    }
}

class ArbolBinarioBusqueda {
    Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo raiz, int valor) {
        // Si la raíz actual es null, crear un nuevo nodo con el valor
        if (raiz == null) {
            // TODO 5: retornar el nuevo nodo creado

        }
        if (valor < raiz.valor) {
            raiz.izquierdo = insertarRecursivo(raiz.izquierdo, valor);
        }
        else if (valor > raiz.valor) {
            raiz.derecho = insertarRecursivo(raiz.derecho, valor);
        }
        return raiz;
    }

    // Método para recorrer el árbol en inorden (izquierda, raíz, derecha)
    public void inOrder(Nodo nodo) {
        if (nodo != null) {
            // TODO 6: llamada recursiva para recorrer el subárbol izquierdo

            // Imprimir el valor del nodo actual
            System.out.print(nodo.valor + " ");

            // TODO 7: llamada recursiva para recorrer el subárbol derecho

        }
    }
}
