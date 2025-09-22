package back;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class ProcessadorTexto {

    public static List<String> processar(String caminho) throws IOException {
        String conteudo = LeitorArquivo.ler(caminho);
        return filtrarPalavras(conteudo);
    }

    public static String ler(String caminho) throws IOException{
        String content = LeitorArquivo.ler(caminho);
        return content;
    }

    private static List<String> filtrarPalavras(String conteudo) {
        String[] palavras = conteudo.split("\\W+");
        List<String> palavrasValidas = new ArrayList<>();

        for (String p : palavras) {
            if (!p.isEmpty() && !StopWords.isStopWord(p)) {
                palavrasValidas.add(p);
            }
        }
        return palavrasValidas;
    }
}