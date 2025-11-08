/**
 * This class is the blueprint for the entire Binary Tree.
 * It manages all the nodes by holding a reference to the root node.
 */
public class BinaryTree {

    // The starting point of our tree (the very first node).
    Node root;

    // ---------------- PRE-ORDER TRAVERSAL ----------------
    // (Root -> Left -> Right)
    public void traversePreOrder() {
        System.out.println("\n--- Pre-Order Traversal (Root -> Left -> Right) ---");
        traversePreOrderRecursive(root);
        System.out.println(); // Add a new line for clean output
    }

    private void traversePreOrderRecursive(Node node) {
        if (node == null) {
            return; // Base case: stop at null
        }

        // 1. Visit Root
        System.out.print(node.data + " -> ");
        // 2. Go Left
        traversePreOrderRecursive(node.left);
        // 3. Go Right
        traversePreOrderRecursive(node.right);
    }

    // ---------------- IN-ORDER TRAVERSAL ----------------
    // (Left -> Root -> Right)
    public void traverseInOrder() {
        System.out.println("\n--- In-Order Traversal (Left -> Root -> Right) ---");
        traverseInOrderRecursive(root);
        System.out.println();
    }

    private void traverseInOrderRecursive(Node node) {
        if (node == null) {
            return; // Base case: stop at null
        }

        // 1. Go Left
        traverseInOrderRecursive(node.left);
        // 2. Visit Root
        System.out.print(node.data + " -> ");
        // 3. Go Right
        traverseInOrderRecursive(node.right);
    }

    // ---------------- POST-ORDER TRAVERSAL ----------------
    // (Left -> Right -> Root)
    public void traversePostOrder() {
        System.out.println("\n--- Post-Order Traversal (Left -> Right -> Root) ---");
        traversePostOrderRecursive(root);
        System.out.println();
    }

    private void traversePostOrderRecursive(Node node) {
        if (node == null) {
            return; // Base case: stop at null
        }

        // 1. Go Left
        traversePostOrderRecursive(node.left);
        // 2. Go Right
        traversePostOrderRecursive(node.right);
        // 3. Visit Root
        System.out.print(node.data + " -> ");
    }
}
