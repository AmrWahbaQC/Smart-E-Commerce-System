// =====================================================================
    // TASK 7: TOP-K  (K cheapest and K most expensive products from BST)
    // ---------------------------------------------------------------------
    // What this part does:
    //   topKCheapest(k)  -> returns up to K cheapest products in ascending
    //                       order (price, then product ID), stopping after K
    //   topKExpensive(k) -> returns up to K most expensive products in
    //                       descending order, stopping after K
    //
    // Private helpers (needed by topKCheapest & topKExpensive, send together):
    //   collectCheapest(), collectExpensive(), countNodes(), shrinkIfNeeded()
    //
    // Rules followed: arrays and nodes only (no ArrayList/Stack/Queue/Map),
    // stops traversal after K results, returns the same Product objects
    // stored in the tree (no copies).
    // =====================================================================

    // Walks the tree in-order (left -> node -> right) from cheapest to most
    // expensive and stops once K products are collected.
    public Product[] topKCheapest(int k) {
        if (root == null || k <= 0) {
            return new Product[0];
        }
        int total = countNodes(root);
        int limit = Math.min(k, total);
        Product[] result = new Product[limit];
        int[] index = {0}; // shared position in the result array
        collectCheapest(root, limit, result, index);
        return shrinkIfNeeded(result, index[0]);
    }

    // Walks the tree in reverse in-order (right -> node -> left) from most
    // expensive to cheapest and stops once K products are collected.
    public Product[] topKExpensive(int k) {
        if (root == null || k <= 0) {
            return new Product[0];
        }
        int total = countNodes(root);
        int limit = Math.min(k, total);
        Product[] result = new Product[limit];
        int[] index = {0}; // shared position in the result array
        collectExpensive(root, limit, result, index);
        return shrinkIfNeeded(result, index[0]);
    }

    // Collects nodes in ascending order and halts early once index reaches k.
    private void collectCheapest(BSTNode node, int k, Product[] result, int[] index) {
        if (node == null || index[0] >= k) {
            return;
        }
        collectCheapest(node.left, k, result, index);
        if (index[0] < k) {
            result[index[0]++] = node.data;
        }
        collectCheapest(node.right, k, result, index);
    }

    // Collects nodes in descending order and halts early once index reaches k.
    private void collectExpensive(BSTNode node, int k, Product[] result, int[] index) {
        if (node == null || index[0] >= k) {
            return;
        }
        collectExpensive(node.right, k, result, index);
        if (index[0] < k) {
            result[index[0]++] = node.data;
        }
        collectExpensive(node.left, k, result, index);
    }

    // Counts total nodes in the subtree to size the initial result array safely.
    private int countNodes(BSTNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    // Trims the result array if fewer than limit items were actually added.
    private Product[] shrinkIfNeeded(Product[] arr, int actualSize) {
        if (actualSize == arr.length) {
            return arr;
        }
        Product[] trimmed = new Product[actualSize];
        for (int i = 0; i < actualSize; i++) {
            trimmed[i] = arr[i];
        }
        return trimmed;
    }