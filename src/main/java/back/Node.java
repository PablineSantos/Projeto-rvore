package back;

public class Node {
	String word;
	int qnt;
	int state;
	Node right;
	Node left;

	public Node(String word){
		this.word = word;
		this.qnt = 1;
		this.state = 0;
		this.right = null;
		this.left = null;
	}

	public String getWord() {
		return word;
	}

	public void setWord(String word) {
		this.word = word;
	}

	public int getQnt() {
		return qnt;
	}

	public void setQnt(int qnt) {
		this.qnt = qnt;
	}

	public Node getRight() {
		return right;
	}

	public void setRight(Node right) {
		this.right = right;
	}

	public Node getLeft() {
		return left;
	}

	public void setLeft(Node left) {
		this.left = left;
	}

	
}
