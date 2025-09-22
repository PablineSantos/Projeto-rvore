package back;

public record MetricasDesempenho(String nomeEstrutura, long comparacoes, long tempoMs) {

    // Este metodo ajuda a formatar a saída como foi nos pedido no PDF
    public String getTextoFormatado() {
        // Exemplo de saída: "arvore avl:\n53 comparações\n0.99 segundos\n"
        return String.format("%s:\n%d comparações\n%.2f segundos\n",
                nomeEstrutura,
                comparacoes,
                tempoMs / 1000.0); // Converte milissegundos para segundos
    }
}