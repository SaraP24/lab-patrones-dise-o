// Objeto real: el documento que queremos proteger.
public class Documento {

    // TODO 1: declará el atributo privado contenido (String).

    // Constructor con parámetros.
    public Documento(String contenido) {
        // TODO 2: guardá el contenido recibido.
    }

    // Método para ver el contenido del Documento.
    public void verContenido() {
        // TODO 3: mostrá "Contenido de Documento: " seguido del contenido.
    }
}

// Proxy de protección: controla el acceso al Documento real.
public class ProxyDocumento {

    // Atributos.
    private Documento documento;
    private boolean tienePermiso;

    // Constructor con parámetros.
    public ProxyDocumento(Documento documento, boolean tienePermiso) {
        // TODO 4: guardá el documento y el permiso.
    }

    // Método para ver contenido.
    public void verContenido() {
        // TODO 5: si tiene permiso, delegá en documento.verContenido().
        // TODO 6: si no, mostrá exactamente:
        //         Acceso denegado. No tienes permisos para ver el contenido de este documento.
    }
}
