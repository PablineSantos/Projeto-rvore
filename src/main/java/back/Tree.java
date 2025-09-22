package back;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Tree {
    Node root;

    public Tree() {
        this.root = null;
    }

    // Insere com rebalanceamento
    public HashMap<String, Long> insert(String word) {
        return insertInternal(word, true);
    }

    // Insere sem rebalanceamento
    public HashMap<String, Long> insertN(String word) {
        return insertInternal(word, false);
    }

    // Método interno comum para insert e insertN
    private HashMap<String, Long> insertInternal(String word, boolean rebalance) {
        HashMap<String, Long> h = new HashMap<>();
        long compareCount = 0L;
        long startTime = System.currentTimeMillis();
        Node current = root;

        if (current == null) {
            root = new Node(word);
            if (rebalance) root = noteNodes(root);
            else computeHeightsAndSetStates(root);

            h.put("Compare", 1L);
            h.put("Tempo", System.currentTimeMillis() - startTime);
            return h;
        }

        while (true) {
            int cmp = Words.compare(current.word, word);
            compareCount++;

            if (cmp >= 0) {
                if (cmp == 0) {
                    current.qnt++;
                    h.put("Compare", compareCount);
                    h.put("Tempo", System.currentTimeMillis() - startTime);
                    return h;
                }
                if (current.left == null) {
                    current.left = new Node(word);
                    break;
                } else {
                    current = current.left;
                }
            } else {
                if (current.right == null) {
                    current.right = new Node(word);
                    break;
                } else {
                    current = current.right;
                }
            }
        }

        if (rebalance) root = noteNodes(root);
        else computeHeightsAndSetStates(root);

        h.put("Compare", compareCount);
        h.put("Tempo", System.currentTimeMillis() - startTime);
        return h;
    }

    // Rebalanceia toda a árvore
    public Node noteNodes(Node n) {
        if (n == null) return null;

        n.left = noteNodes(n.left);
        n.right = noteNodes(n.right);

        return count(n);
    }

    public Node count(Node n) {
        int lh = size(n.left);
        int rh = size(n.right);
        n.state = lh - rh;

        if (n.state > 1 || n.state < -1) return balance(n);

        return n;
    }

    public Node balance(Node n) {
        if (n.state > 1) {
            if (size(n.left.left) < size(n.left.right)) n.left = rotateLeft(n.left);
            return rotateRight(n);
        }
        if (n.state < -1) {
            if (size(n.right.left) > size(n.right.right)) n.right = rotateRight(n.right);
            return rotateLeft(n);
        }
        return n;
    }

    public Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.state = size(y.left) - size(y.right);
        x.state = size(x.left) - size(x.right);

        return x;
    }

    public Node rotateLeft(Node x) {
        Node y = x.right;
        Node T1 = y.left;

        y.left = x;
        x.right = T1;

        x.state = size(x.left) - size(x.right);
        y.state = size(y.left) - size(y.right);

        return y;
    }

    public int size(Node n) {
        if (n == null) return 0;
        return 1 + Math.max(size(n.left), size(n.right));
    }

    private int computeHeightsAndSetStates(Node n) {
        if (n == null) return 0;
        int lh = computeHeightsAndSetStates(n.left);
        int rh = computeHeightsAndSetStates(n.right);
        n.state = lh - rh;
        return Math.max(lh, rh) + 1;
    }

    public void printTree(Node node, String prefix, boolean isLeft, StringBuilder output) {
        if (node != null) {
            output.append(prefix)
                  .append(isLeft ? "├── " : "└── ")
                  .append(node.word).append(" (").append(node.qnt).append(") [")
                  .append(node.state).append("]\n");
            printTree(node.left, prefix + (isLeft ? "│   " : "    "), true, output);
            printTree(node.right, prefix + (isLeft ? "│   " : "    "), false, output);
        }
    }

    public String TreeString(Node root) {
        StringBuilder output = new StringBuilder();
        printTree(root, "", false, output);
        return output.toString();
    }

    public Node getRoot() { return root; }
    public void setRoot(Node root) { this.root = root; }
}
