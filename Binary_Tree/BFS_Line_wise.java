public void printLevelOrderLineByLine(Node root) {
    if (root == null) {
        return;
    }

    Queue<Node> q = new LinkedList<>();
    q.add(root);

    while (!q.isEmpty()) {
        // Number of nodes at the current level
        int levelSize = q.size();

        // Process all nodes for the current level
        for (int i = 0; i < levelSize; i++) {
            Node f = q.remove();
            System.out.print(f.data + " ");

            if (f.left != null) {
                q.add(f.left);
            }
            if (f.right != null) {
                q.add(f.right);
            }
        }
        
        // Move to the next line after finishing the current level
        System.out.println();
    }
}
