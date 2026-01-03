public class BST {
    private static class Node {
        int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    private Node root;

    public void insert(int x) {
        root = insertRec(root, x);
    }
    private Node insertRec(Node node, int x) {
        if (node == null) return new Node(x);
        if (x < node.val) node.left = insertRec(node.left, x);
        else if (x > node.val) node.right = insertRec(node.right, x);
        return node;
    }

    public boolean search(int x) {
        return searchRec(root, x);
    }
    private boolean searchRec(Node node, int x) {
        if (node == null) return false;
        if (node.val == x) return true;
        return x < node.val ? searchRec(node.left, x) : searchRec(node.right, x);
    }

    public void delete(int x) {
        root = deleteRec(root, x);
    }
    private Node deleteRec(Node node, int x) {
        if (node == null) return null;
        if (x < node.val) node.left = deleteRec(node.left, x);
        else if (x > node.val) node.right = deleteRec(node.right, x);
        else {
            // node to delete
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // two children: get inorder successor (smallest in right)
            node.val = minValue(node.right);
            node.right = deleteRec(node.right, node.val);
        }
        return node;
    }
    private int minValue(Node node) {
        int minv = node.val;
        while (node.left != null) {
            node = node.left;
            minv = node.val;
        }
        return minv;
    }

    public void inorderTraversal() {
        inorderRec(root);
        System.out.println();
    }
    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.val + " ");
        inorderRec(node.right);
    }
}
