package back;

import java.util.*;

public class RelatorioFinal {
    private List<MetricasDesempenho> metricas;
    private Map<String, Integer> frequenciaPalavras;

    public RelatorioFinal() {
        this.metricas = metricas;
        this.frequenciaPalavras = frequenciaPalavras;
    }

    // Metodo que formata o RELATÓRIO COMPLETO para o Label, porém não está funcionando.
    public String getTextoFormatadoParaLabel() {

        StringBuilder sb = new StringBuilder();

        // --- PARTE 1: PERFORMANCE (Seu código aqui já estava correto) ---
        metricas.sort(Comparator.comparingLong(MetricasDesempenho::tempoMs));
        sb.append("--- DESEMPENHO DAS ESTRUTURAS ---\n");
        for (MetricasDesempenho metrica : metricas) {
            sb.append(metrica.getTextoFormatado()).append("\n");
        }

        // --- PARTE 2: FREQUÊNCIA (Código corrigido) ---

        // 2a. Converte o Map para uma List de objetos para facilitar a ordenação
        List<Map.Entry<String, Integer>> listaDeFrequencia = new ArrayList<>(frequenciaPalavras.entrySet());

        // 2b. Ordena a lista usando a classe Words para a ordem alfabética correta
        listaDeFrequencia.sort((entry1, entry2) -> Words.compare(entry1.getKey(), entry2.getKey()));

        // 2c. Adicione o resultado da lista JÁ ORDENADA ao seu relatório
        sb.append("--- FREQUÊNCIA DAS PALAVRAS ---\n");
        for (Map.Entry<String, Integer> entry : listaDeFrequencia) {
            // Agora usamos o sb.append() para adicionar as palavras a string
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        return sb.toString();
    }
}