package datatypes;

class Node {
    int data;
    Node left, right;
    
    Node(int data) {
        this.data = data;
    }
}

public class BST {
    Node root;

    Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }
        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }

    boolean search(Node root, int value) {
        if (root == null) {
            return false;
        }
        if (root.data == value) {
            return true;
        }
        if (value < root.data) {
            return search(root.left, value);
        }
        return search(root.right, value);
    }

    void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    void postorder(Node root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    Node delete(Node root, int value) {
        if (root == null) return null;
        if (value < root.data) {
            root.left = delete(root.left, value);
        }
        else if (value > root.data) {
            root.right = delete(root.right, value);
        }
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node min = findMin(root.right);
            root.data = min.data;
            root.right = delete(root.right, min.data);
        }
        return root;
    }
}