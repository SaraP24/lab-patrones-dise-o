class Nodo {
    // Atributo que guarda el valor entero del nodo
    int valor;
    // Referencias al hijo izquierdo y derecho del nodo
    Nodo izquierdo;
    Nodo derecho;

    // Constructor que inicializa el nodo con un valor
    public Nodo(int valor) {
        // Asignar el valor recibido al atributo 'valor'
        this.valor = valor;
        // Inicializar los hijos izquierdo y derecho como 'null'
        this.izquierdo = null;
        this.derecho = null;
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
            // Retornar el nuevo nodo creado
            return new Nodo(valor);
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
            // Llamada recursiva para recorrer el subárbol izquierdo
            inOrder(nodo.izquierdo);
            // Imprimir el valor del nodo actual
            System.out.print(nodo.valor + " ");
            // Llamada recursiva para recorrer el subárbol derecho
            inOrder(nodo.derecho);
        }
    }
}
