package com.example.trabalhoarvoresv;

import back.*;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert; //Popup
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;


// CLASSE QUE CONTROLA A INTERFACE COM O BACK (CONTROLADOR)
public class analiseController {

    @FXML
    private TextField enderecoArquivo;
    @FXML
    private Button btnAnalisar;
    @FXML
    private Button btnLimpar;
    @FXML
    private Label lblTexto;
    @FXML
    private Label lblArvore;
    @FXML
    private Label lblArvoreAVL;
    @FXML
    private Label lblresultado;
    @FXML
    private TextField insertText;
    @FXML
    private Button btnInserButton;

    Tree t = new Tree();
    Tree avl = new Tree();

    String fulText = "";

    private List<String> todasAsPalavras = new ArrayList<>();

    @FXML
    protected void onBtnAnalisarClick() {

        String caminho = enderecoArquivo.getText();

        if (caminho == null || caminho.trim().isEmpty()) {
            mostrarAlerta("Erro de Validação", "Erro! Insira o endereço do documento.", AlertType.ERROR);
            return; // Sai do metodo
        }

        try {
            
            //todasAsPalavras.clear();

            List<String> palavrasFiltradas = ProcessadorTexto.processar(caminho);
            //todasAsPalavras.addAll(palavrasFiltradas);

            // Tempo Lista
            long tempoInicioLista = System.currentTimeMillis();
            for(String i : palavrasFiltradas){
                if(Lista.buscaBinaria(todasAsPalavras, i) != -1) continue;

                todasAsPalavras.add(i);
                Collections.sort(todasAsPalavras); // Ordena a lista principal

            }
            long duracaoListaMs = System.currentTimeMillis() - tempoInicioLista;

            Long tComp = 0L;
            // Tempo arvore
            Long tt = System.currentTimeMillis();
            for(String i : ProcessadorTexto.processar(caminho)){
                HashMap<String, Long> a = t.insertN(i);
                tComp += a.get("Compare");
            }
            Long ttf = System.currentTimeMillis() - tt;

            // Tempo arvore AVL
            Long avlComp = 0L;
            Long avlt = System.currentTimeMillis();
            for(String i : ProcessadorTexto.processar(caminho)){
                HashMap<String, Long> a = avl.insert(i);
                avlComp += a.get("Compare");
            }
            Long avltf = System.currentTimeMillis() - avlt;

            String relatorioParaExibir = Lista.obterListaOrdenadaComoString(todasAsPalavras);
            //lblresultado.setText("Duração"+duracaoListaMs);
            lblresultado.setText("Tempo para ordenação: " + duracaoListaMs + "\n" + relatorioParaExibir);

            // fulText += ProcessadorTexto.ler(caminho);

            fulText += " " + ProcessadorTexto.ler(caminho);
            
            lblTexto.setText(fulText);

            // Arvore normal
            lblArvore.setText("Tempo para Inserir tudo, (em milisegundos): "+ ttf + " Comparações: "+tComp+ "\n"+ t.TreeString(t.getRoot()));

            // Arvore AVL
            lblArvoreAVL.setText("Tempo para Inserir tudo, (em milisegundos): "+ avltf + " Comparações: "+avlComp+ "\n"+ avl.TreeString(avl.getRoot()));


        } catch (IOException e) {
            mostrarAlerta("Erro de Arquivo", "Não foi possível encontrar ou ler o arquivo: " + e.getMessage(), AlertType.ERROR);
        } catch (Exception e) {
            mostrarAlerta("Erro Inesperado", "Ocorreu um erro: " + e.getMessage(), AlertType.ERROR);
        }


    }

    @FXML
    protected void onLimparButtonClick() {
        enderecoArquivo.clear();lblTexto.setText("");
        t = new Tree();
        avl = new Tree();
        fulText = "";
        lblArvore.setText("");
        lblArvoreAVL.setText("");
        todasAsPalavras = new ArrayList<>();
        lblTexto .setText("");
        lblresultado.setText("");
    }

    // Cria e exibe os POP-UPS
    private void mostrarAlerta(String titulo, String mensagem, AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null); // Deixar nulo para um visual mais simples
        alert.setContentText(mensagem);
        // Faz com que o alerta permaneça aberto
        alert.showAndWait();
    }

    @FXML
    protected void onBtnInsertClick() {

    long tComp = 0L;
    long avlComp = 0L;

    String wordToInsert = insertText.getText();
    List<String> lis = Lista.getPalavras(wordToInsert);
    todasAsPalavras.addAll(lis);

    fulText += " " + insertText.getText();
    lblTexto.setText(fulText);

    // Inserção na árvore normal
    long tt = System.currentTimeMillis();
    for (String i : lis) {
        HashMap<String, Long> a = t.insertN(i); // agora insertN retorna HashMap
        tComp += a.getOrDefault("Compare", 0L);
    }
    long ttf = System.currentTimeMillis() - tt;

    // Inserção na árvore AVL
    long avlt = System.currentTimeMillis();
    for (String i : lis) {
        HashMap<String, Long> a = avl.insert(i);
        avlComp += a.getOrDefault("Compare", 0L);
    }
    long avltf = System.currentTimeMillis() - avlt;

    // Atualiza a lista ordenada
    Long start = System.currentTimeMillis();
    String relatorioParaExibir = Lista.obterListaOrdenadaComoString(todasAsPalavras);
    lblresultado.setText("Duração"+(System.currentTimeMillis()-start));
    lblresultado.setText(relatorioParaExibir);

    // Atualiza visualização das árvores
    lblArvore.setText("Tempo para Inserir tudo (ms): " + ttf + " | Comparações: " + tComp + "\n" + t.TreeString(t.getRoot()));
    lblArvoreAVL.setText("Tempo para Inserir tudo (ms): " + avltf + " | Comparações: " + avlComp + "\n" + avl.TreeString(avl.getRoot()));
}
}