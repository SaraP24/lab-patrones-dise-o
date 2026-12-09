public class Computadora {
    private final String procesador;
    private final int ram;
    private final String almacenamiento;

    // El constructor es privado: solo el Builder puede crear computadoras.
    private Computadora(String procesador, int ram, String almacenamiento) {
        // TODO 1: guardá los tres valores recibidos en los atributos.
        this.procesador = null;
        this.ram = 0;
        this.almacenamiento = null;
    }

    // Método para mostrar las especificaciones de la computadora
    public void mostrarEspecificaciones() {
        // TODO 2: imprimí "Procesador: X, RAM: NGB, Almacenamiento: Y"
    }

    // Clase interna estática que implementa el patrón Builder
    public static class ComputadoraBuilder {
        // TODO 3: declará los atributos procesador (String), ram (int) y almacenamiento (String).

        // Métodos encadenados para establecer los atributos
        public ComputadoraBuilder setProcesador(String procesador) {
            // TODO 4: guardá el valor y devolvé this.
            return null;
        }

        public ComputadoraBuilder setRam(int ram) {
            // TODO 5: guardá el valor y devolvé this.
            return null;
        }

        public ComputadoraBuilder setAlmacenamiento(String almacenamiento) {
            // TODO 6: guardá el valor y devolvé this.
            return null;
        }

        // Método que construye el objeto Computadora
        public Computadora build() {
            // TODO 7: devolvé una nueva Computadora con los tres valores guardados.
            return null;
        }
    }
}
