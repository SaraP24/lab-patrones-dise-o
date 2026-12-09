public class ConfiguracionSistema {
    // Instancia única de la clase
    private static ConfiguracionSistema instancia;

    // Atributos de configuración
    private String hostUrl;
    private int puerto;

    // Constructor privado para evitar instanciación directa
    private ConfiguracionSistema() {
        // TODO 1: asigná "http://localhost" a hostUrl y 8080 a puerto.
    }

    // Método estático que retorna la única instancia de la clase
    public static ConfiguracionSistema getInstancia() {
        // TODO 2: si instancia es null, creá un nuevo ConfiguracionSistema y guardalo en instancia.
        // TODO 3: después de la comprobación, devolvé instancia.
        return null;
    }

    // Métodos de acceso para obtener las configuraciones
    public String getHostUrl() {
        // TODO 4: devolvé hostUrl.
        return null;
    }

    public int getPuerto() {
        // TODO 5: devolvé puerto.
        return 0;
    }
}
