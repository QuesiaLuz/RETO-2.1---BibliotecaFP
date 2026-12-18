import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class PersistenciaCatalogoCsv {
    public void guardar(Path ruta, List<String> lineas) throws IOException {
        Files.write(ruta, lineas, StandardCharsets.UTF_8);
    }

    public List<String> cargar(Path ruta) throws IOException {
        if (!Files.exists(ruta)) {
            return Collections.emptyList();
        }
        return Files.readAllLines(ruta, StandardCharsets.UTF_8);
    }
}

// TODO: conectar PersistenciaCatalogoCsv con el menú y controlar IOException.
