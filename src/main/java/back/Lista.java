package back;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {

    public static int buscaBinaria(List<String> palavrasFiltradas, String palavraProcurada) {

        int inicio = 0;
        int fim = palavrasFiltradas.size() - 1;
        int metade;

        while (inicio <= fim) {
            metade = (inicio + fim) / 2;
            String meioPalvra = palavrasFiltradas.get(metade);

            if (meioPalvra.equals(palavraProcurada)) {
                return metade;
            } else if (meioPalvra.compareTo(palavraProcurada) < 0) {
                inicio = metade + 1;
            } else {
                fim = metade - 1;
            }
        }
        return -1;
    }

    public static String obterListaOrdenadaComoString(List<String> palavrasFiltradas) {
       

        StringBuilder construtorDeString = new StringBuilder();

        construtorDeString.append("Quantidade de Palavras Analisadas: " + palavrasFiltradas.size());

        
        long tempoInicioLista = System.currentTimeMillis();
        Collections.sort(palavrasFiltradas);
        long duracaoListaNs = System.currentTimeMillis() - tempoInicioLista;

        //construtorDeString.append("\n\nTempo de inserção, (em milisegundos): " + duracaoListaNs);

       
        construtorDeString.append("\n\n--- Lista de Palavras Ordenadas ---\n\n");

        // Adiciona cada palavra da lista ao StringBuilder, com uma quebra de linha
        for (String palavra : palavrasFiltradas) {
            construtorDeString.append(palavra).append("\n");
        }

        return construtorDeString.toString();
    }

    //Mostra apenas no terminal
    public static void mostrarListaOrdenada(List<String> palavrasFiltradas) {
        System.out.println("\nAqui estão as palavras ordenadas: ");
        Collections.sort(palavrasFiltradas);
        for (String palavra : palavrasFiltradas) {
            System.out.print(palavra + " ");
        }
    }

    public static void mostrarLetrasMaiusculas(List<String> palavrasFiltradas) {
        System.out.println("\n\nAqui estão as letras maiúsculas");
        for (String palavra : palavrasFiltradas) {
            System.out.println(palavra);
        }

    }

    public static void mostrarQuantidade(List<String> palavrasFiltradas) {
        // Mostrar quantidade de palavras
        System.out.println("\nQuantidade de palavras: " + palavrasFiltradas.size());
    }

    public static List<String> getPalavras(String texto) {
        String[] palavras = texto.split("[\\s,.]+");
        List<String> listaDePalavras = new ArrayList<>();

        for (String palavra : palavras) {
            if (!palavra.trim().isEmpty()) {
                listaDePalavras.add(palavra);
            }
        }
        return listaDePalavras;
    }

    public int binarySearch(List<String> a, String b) {
        int low = 0;
        int high = a.size() - 1;
    
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = a.get(mid).compareTo(b);
    
            if (cmp == 0) {
                return mid; // found
            } else if (cmp < 0) {
                low = mid + 1; // b is bigger → search right
            } else {
                high = mid - 1; // b is smaller → search left
            }
        }
        return -1; // not found
    }
}
