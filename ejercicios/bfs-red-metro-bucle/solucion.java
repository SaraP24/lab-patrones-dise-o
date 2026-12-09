import java.util.*;

public class BFSRedMetro {

    public void bfsRedMetro(Map<String, List<String>> redMetro, String estacionInicio) {
        // Cola para gestionar las estaciones pendientes por visitar.
        Queue<String> cola = new LinkedList<>();
        // Conjunto para registrar las estaciones que ya han sido visitadas.
        Set<String> visitados = new HashSet<>();

        // Agregar la estación inicial a la cola y marcarla como visitada.
        cola.add(estacionInicio);
        visitados.add(estacionInicio);

        // Mientras la cola no esté vacía, procesamos las estaciones.
        while (!cola.isEmpty()) {
            // Extraemos la estación actual de la cola
            String estacionActual = cola.poll();
            // Imprimimos la estación actual como parte del recorrido BFS
            System.out.print(estacionActual + " ");

            // Recorremos las estaciones conectadas a la actual
            for (String estacionConectada : redMetro.getOrDefault(estacionActual, new ArrayList<>())) {
                // Si no fue visitada, la encolamos y la marcamos como visitada
                if (!visitados.contains(estacionConectada)) {
                    cola.add(estacionConectada);
                    visitados.add(estacionConectada);
                }
            }
        }
    }
}
