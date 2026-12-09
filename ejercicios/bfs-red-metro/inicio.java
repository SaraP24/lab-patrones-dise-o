import java.util.*;

public class BFSRedMetro {

    // Completa los parámetros: recibe la red (Map<String, List<String>> redMetro) y la estación inicial (String inicio).
    public void bfsRedMetro(/* TODO 1: parámetros */) {
        // TODO 2: cola para gestionar las estaciones pendientes por visitar

        // TODO 3: conjunto para registrar las estaciones ya visitadas


        // TODO 4: agregar la estación inicial a la cola y marcarla como visitada


        // Mientras la cola no esté vacía, procesamos las estaciones
        while (false /* TODO 5: condición */) {
            // Extraemos la estación actual de la cola
            String estacionActual = null; // TODO 6
            // Imprimimos la estación actual como parte del recorrido BFS
            System.out.print(estacionActual + " ");

            // Obtenemos todas las estaciones conectadas a la estación actual
            for (String estacionConectada : redMetro.getOrDefault(estacionActual, new ArrayList<>())) {
                // Si la estación conectada aún no ha sido visitada, la agregamos a la cola y la marcamos como visitada
                if (!visitados.contains(estacionConectada)) {
                    // TODO 7


                }
            }
        }
    }
}
