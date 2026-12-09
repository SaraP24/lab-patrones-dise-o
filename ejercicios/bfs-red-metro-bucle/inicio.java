import java.util.*;

public class BFSRedMetro {

    public void bfsRedMetro(Map<String, List<String>> redMetro, String estacionInicio) {
        // Cola para gestionar las estaciones pendientes por visitar. (Parte de la solución, recomendamos NO borrar).
        Queue<String> cola = new LinkedList<>();
        // Conjunto para registrar las estaciones que ya han sido visitadas. (Parte de la solución, recomendamos NO borrar).
        Set<String> visitados = new HashSet<>();

        // Agregar la estación inicial a la cola y marcarla como visitada.  (Parte de la solución, recomendamos NO borrar).
        cola.add(estacionInicio);
        visitados.add(estacionInicio);

        // Mientras la cola no esté vacía, procesamos las estaciones. (Ayuda.)

        // Completa el resto del código siguiendo la pauta dada aquí.

    }
}
