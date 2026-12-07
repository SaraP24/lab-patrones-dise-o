import java.util.*;

public class DFSRedTrenes {

    public static void dfsIterativa(Map<String, List<String>> red, String inicio) {
        Set<String> visitadas = new HashSet<>();
        Stack<String> pila = new Stack<>();
        pila.push(inicio);

        while (!pila.isEmpty()) {
            String actual = pila.pop();

            if (!visitadas.contains(actual)) {
                System.out.println(actual);
                visitadas.add(actual);

                // Copia: la lista original puede ser inmutable (List.of) y no debe cambiar.
                List<String> vecinos = new ArrayList<>(red.getOrDefault(actual, new ArrayList<>()));
                Collections.reverse(vecinos);

                for (String vecino : vecinos) {
                    if (!visitadas.contains(vecino)) {
                        pila.push(vecino);
                    }
                }
            }
        }
    }

}
