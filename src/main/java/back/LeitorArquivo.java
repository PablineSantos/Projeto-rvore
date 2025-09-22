package back;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class LeitorArquivo {

    public static String ler(String caminho) throws IOException {
        return new String(Files.readAllBytes(Paths.get(caminho))).toLowerCase();
    }
}
