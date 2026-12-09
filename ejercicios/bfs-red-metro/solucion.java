import java.util.*;

public class BFSRedMetro {

    public void bfsRedMetro(Map<String, List<String>> redMetro, String inicio) {
        // Cola para gestionar las estaciones pendientes por visitar
        Queue<String> cola = new LinkedList<>();
        // Conjunto para registrar las estaciones ya visitadas
        Set<String> visitados = new HashSet<>();

        // Agregar la estación inicial a la cola y marcarla como visitada
        cola.add(inicio);
        visitados.add(inicio);

        // Mientras la cola no esté vacía, procesamos las estaciones
        while (!cola.isEmpty()) {
            // Extraemos la estación actual de la cola
            String estacionActual = cola.poll();
            // Imprimimos la estación actual como parte del recorrido BFS
            System.out.print(estacionActual + " ");

            // Obtenemos todas las estaciones conectadas a la estación actual
            for (String estacionConectada : redMetro.getOrDefault(estacionActual, new ArrayList<>())) {
                // Si la estación conectada aún no ha sido visitada, la agregamos a la cola y la marcamos como visitada
                if (!visitados.contains(estacionConectada)) {
                    cola.add(estacionConectada);
                    visitados.add(estacionConectada);
                }
            }
        }
    }
}
