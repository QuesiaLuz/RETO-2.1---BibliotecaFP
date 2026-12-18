// Borrador inicial de búsqueda por título o autor para Biblioteca-FP (Issue #2)
public class BusquedaCatalogo {
    public static boolean coincide(String campo, String consulta) {
        if (campo == null || consulta == null) {
            return false;
        }
        return campo.toLowerCase().contains(consulta.toLowerCase());
    }
}

// TODO: conectar BusquedaCatalogo.coincide(...) con el menú principal de la aplicación.
