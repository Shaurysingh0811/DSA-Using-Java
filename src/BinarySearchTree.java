class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;

    }
}
public class BinarySearchTree {

    Node root;

    void insert(int value) {
        root = insertRec(root, value);
    }
    Node insertRec(Node root, int value) {

        if (root == null) {
            root = new Node(value);
            return root;

        }
        if (value < root.data)
            root.left = insertRec(root.left, value);
        else if (value > root.data)
            root.right = insertRec(root.right, value);

        return root;
    }
    void inorder(Node root) {
        if (root !=null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);

        }
    }
    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);
    }
}
