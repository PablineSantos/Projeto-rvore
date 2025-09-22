package back;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
	 static Scanner scanner = new Scanner(System.in);
	    static List<String> palavrasFiltradas ;
	    
	  public static void main(String[] args) throws IOException {
		
			/*System.out.print("Digite o texto: ");
			String texto = scanner.nextLine();*/
		        
		        palavrasFiltradas= ProcessadorTexto.processar( "C:/Users/Hatus Gabriel/Desktop/teste.txt");

		        Lista.mostrarListaOrdenada(palavrasFiltradas);
		        Lista.mostrarLetrasMaiusculas(palavrasFiltradas);
		        Lista.mostrarQuantidade(palavrasFiltradas);

		        System.out.print("Informa a palavra para procurar na busca binária: ");
		        String palavraProcurada = scanner.nextLine();

		        long startTime = System.currentTimeMillis();
		        int indice = Lista.buscaBinaria(palavrasFiltradas, palavraProcurada);
		        long endTime = System.currentTimeMillis();
		        
		        if (indice != -1) {
		            System.out.println("Palavra encontrada na posição: " + indice);
		        } else {
		            System.out.println("Palavra não encontrada.");
		        }

		        System.out.println("Tempo de execução da busca binária: " + (endTime - startTime) + " ms");

		    

	        Tree t = new Tree();

	        for(String i : palavrasFiltradas){
	            t.insert(i);
	        }
	        //t.printTree(t.root, "", false);

	        System.out.printf("\nContagem tem: %d",t.size(t.root));
	        System.out.printf("\nContagem Direita tem: %d",t.size(t.root.right));
	        System.out.printf("\nContagem Esquerda tem: %d",t.size(t.root.left));
	    }
}
