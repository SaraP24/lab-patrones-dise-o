public class ConfiguracionSistema {
    // Instancia única de la clase
    private static ConfiguracionSistema instancia;

    // Atributos de configuración
    private String hostUrl;
    private int puerto;

    // Constructor privado para evitar instanciación directa
    private ConfiguracionSistema() {
        this.hostUrl = "http://localhost";
        this.puerto = 8080;
    }

    // Método estático que retorna la única instancia de la clase
    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }

        return instancia;
    }

    // Métodos de acceso para obtener las configuraciones
    public String getHostUrl() {
        return hostUrl;
    }

    public int getPuerto() {
        return puerto;
    }
}
