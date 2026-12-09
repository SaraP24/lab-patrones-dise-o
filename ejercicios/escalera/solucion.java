import java.util.*;

public class Escalera {

    // Las ayudas se basan en usar recursividad pura (menos complejidad para programarlo).

    public int contarFormas(int n) {

        // Caso base: si n es menor que 0, no es posible llegar a la cima de la escalera.
        if (n < 0) {
            return 0;
        }
        // Si n es exactamente 0, hay 1 forma de quedarse.
        if (n == 0) {
            return 1;
        }
        // Llamadas recursivas para calcular las formas de llegar.
        return contarFormas(n - 1) + contarFormas(n - 2) + contarFormas(n - 3);
    }
}
