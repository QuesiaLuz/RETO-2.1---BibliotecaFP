import java.util.ArrayList;
import java.util.List;

public class HistorialPrestamos {
    private final List<String> registros = new ArrayList<>();

    public void registrar(String registro) {
        if (registro != null && !registro.isBlank()) {
            registros.add(registro);
        }
    }

    public List<String> listar() {
        return new ArrayList<>(registros);
    }
}
