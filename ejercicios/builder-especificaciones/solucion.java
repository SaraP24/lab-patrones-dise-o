public class Computadora {
    private final String procesador;
    private final int ram;
    private final String almacenamiento;

    private Computadora(String procesador, int ram, String almacenamiento) {
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    // Método para mostrar las especificaciones de la computadora
    public void mostrarEspecificaciones() {
        System.out.println("Procesador: " + procesador + ", RAM: " + ram + "GB, Almacenamiento: " + almacenamiento);
    }

    // Clase interna estática que implementa el patrón Builder
    public static class ComputadoraBuilder {
        private String procesador;
        private int ram;
        private String almacenamiento;

        // Métodos encadenados para establecer los atributos
        public ComputadoraBuilder setProcesador(String procesador) {
            this.procesador = procesador;
            return this;
        }

        public ComputadoraBuilder setRam(int ram) {
            this.ram = ram;
            return this;
        }

        public ComputadoraBuilder setAlmacenamiento(String almacenamiento) {
            this.almacenamiento = almacenamiento;
            return this;
        }

        // Método que construye el objeto Computadora
        public Computadora build() {
            return new Computadora(procesador, ram, almacenamiento);
        }
    }
}
