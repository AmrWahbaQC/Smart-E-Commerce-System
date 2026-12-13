public class BST {
    private BSTNode root;

    public BST() {
        this.root = null;
    }

    // Order: price first, then productId. Smaller goes left.
    /// @return -1 if a < b, 1 if a > b, 0 if same product.
    public int compare(Product a, Product b) {
        int priceComparison = Integer.compare(a.price, b.price);
        if (priceComparison != 0) {
            return priceComparison;
        }
        return Integer.compare(a.productId, b.productId);
    }

    // ================= BST-A: Insert and Print =================
    public void insert(Product product) {
        if (product == null)
            return;
        BSTNode node = new BSTNode(product);
        if (root == null) {
            root = node;
            return;
        }
        BSTNode current = root;
        while (true) {
            int cmp = compare(current.data, node.data);
            if (cmp > 0) {
                if (current.left == null) {
                    current.left = node;
                    return;
                }
                current = current.left;
            } else if (cmp < 0) {
                if (current.right == null) {
                    current.right = node;
                    return;
                }
                current = current.right;
            } else {
                return; // Same product already exists
            }
        }
    }

    public void inorder() {
        if (root == null) {
            System.out.println("Catalog is empty.");
            return;
        }
        inorderRec(root);
    }

    private void inorderRec(BSTNode node) {
        if (node == null)
            return;
        inorderRec(node.left);
        System.out.println(node.data);
        inorderRec(node.right);
    }

    public void preorder() {
        if (root == null) {
            System.out.println("Catalog is empty.");
            return;
        }
        preorderRec(root);
    }

    private void preorderRec(BSTNode node) {
        if (node == null)
            return;
        System.out.println(node.data);
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public void postorder() {
        if (root == null) {
            System.out.println("Catalog is empty.");
            return;
        }
        postorderRec(root);
    }

    private void postorderRec(BSTNode node) {
        if (node == null)
            return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.println(node.data);
    }

    public void displayDescending() {
        if (root == null) {
            System.out.println("Catalog is empty.");
            return;
        }
        postorder(root.left);
        postorder(root.right);
        IO.println(root.data);

    }

    /**
     * Call {@link #inorder(BSTNode)} without make user need to pass root.
     * Displays all products in the tree sorted from cheapest to most expensive.
     */
    public void display() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        displayTreeRec(root, 0);
    }

    private void displayTreeRec(BSTNode node, int level) {
        if (node == null)
            return;
        displayTreeRec(node.right, level + 1);
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }
        System.out.println("-> " + node.data);
        displayTreeRec(node.left, level + 1);
    }

    // ================= BST-B: Search by Price =================
    public Product[] searchPrice(int price) {
        int matches = countPriceMatches(root, price);
        Product[] result = new Product[matches];
        int[] index = { 0 };
        collectPriceMatches(root, price, result, index);
        return result;
    }

    private int countPriceMatches(BSTNode node, int price) {
        if (node == null)
            return 0;
        if (price < node.data.price)
            return countPriceMatches(node.left, price);
        if (price > node.data.price)
            return countPriceMatches(node.right, price);
        return 1 + countPriceMatches(node.left, price) + countPriceMatches(node.right, price);
    }

    private void collectPriceMatches(BSTNode node, int price, Product[] result, int[] index) {
        if (node == null)
            return;
        if (price < node.data.price) {
            collectPriceMatches(node.left, price, result, index);
        } else if (price > node.data.price) {
            collectPriceMatches(node.right, price, result, index);
        } else {
            collectPriceMatches(node.left, price, result, index);
            result[index[0]++] = node.data;
            collectPriceMatches(node.right, price, result, index);
        }
    }

    public Product findMin() {
        if (root == null)
            return null;
        BSTNode current = root;
        while (current.left != null)
            current = current.left;
        return current.data;
    }

    public Product findMax() {
        if (root == null)
            return null;
        BSTNode current = root;
        while (current.right != null)
            current = current.right;
        return current.data;
    }

    // ================= BST-C: Delete =================
    public void delete(int price, int productId) {
        Product key = new Product(productId, "", "", price, 0);
        root = deleteHelper(root, key);
    }

    private BSTNode deleteHelper(BSTNode node, Product key) {
        if (node == null)
            return null;
        int cmp = compare(key, node.data);
        if (cmp < 0) {
            node.left = deleteHelper(node.left, key);
        } else if (cmp > 0) {
            node.right = deleteHelper(node.right, key);
        } else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;
            BSTNode successor = minNode(node.right);
            node.data = successor.data;
            node.right = deleteHelper(node.right, successor.data);
        }
        return node;
    }

    private BSTNode minNode(BSTNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // ================= BST-D: Tree Statistics =================
    public int size() {
        return sizeRec(root);
    }

    private int sizeRec(BSTNode node) {
        if (node == null)
            return 0;
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(BSTNode node) {
        if (node == null)
            return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(BSTNode node) {
        if (node == null)
            return 0;
        if (node.left == null && node.right == null)
            return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    // ================= BST-E: Range and Budget =================
    public Product[] searchRange(int min, int max) {
        if (root == null || min > max)
            return new Product[0];
        int count = countRangeMatches(root, min, max);
        Product[] result = new Product[count];
        int[] index = { 0 };
        collectRangeMatches(root, min, max, result, index);
        return result;
    }

    private int countRangeMatches(BSTNode node, int min, int max) {
        if (node == null)
            return 0;
        if (node.data.price < min) {
            return countRangeMatches(node.right, min, max);
        }
        if (node.data.price > max) {
            return countRangeMatches(node.left, min, max);
        }
        return 1 + countRangeMatches(node.left, min, max) + countRangeMatches(node.right, min, max);
    }

    private void collectRangeMatches(BSTNode node, int min, int max, Product[] result, int[] index) {
        if (node == null)
            return;
        if (node.data.price > min) {
            collectRangeMatches(node.left, min, max, result, index);
        }
        if (node.data.price >= min && node.data.price <= max) {
            result[index[0]++] = node.data;
        }
        if (node.data.price < max) {
            collectRangeMatches(node.right, min, max, result, index);
        }
    }

    public Product findClosest(int budget) {
        if (root == null)
            return null;
        BSTNode current = root;
        Product closest = root.data;

        while (current != null) {
            int currentDiff = Math.abs(current.data.price - budget);
            int closestDiff = Math.abs(closest.price - budget);

            if (currentDiff < closestDiff) {
                closest = current.data;
            } else if (currentDiff == closestDiff) {
                if (current.data.price < closest.price
                        || (current.data.price == closest.price && current.data.productId < closest.productId)) {
                    closest = current.data;
                }
            }

            if (budget < current.data.price) {
                current = current.left;
            } else if (budget > current.data.price) {
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return closest;
    }

    // ================= Task 7: Top-K =================
    public Product[] topKCheapest(int k) {
        if (root == null || k <= 0)
            return new Product[0];
        int total = size();
        int limit = Math.min(k, total);
        Product[] result = new Product[limit];
        int[] index = { 0 };
        collectCheapest(root, limit, result, index);
        return shrinkIfNeeded(result, index[0]);
    }

    public Product[] topKExpensive(int k) {
        if (root == null || k <= 0)
            return new Product[0];
        int total = size();
        int limit = Math.min(k, total);
        Product[] result = new Product[limit];
        int[] index = { 0 };
        collectExpensive(root, limit, result, index);
        return shrinkIfNeeded(result, index[0]);
    }

    private void collectCheapest(BSTNode node, int k, Product[] result, int[] index) {
        if (node == null || index[0] >= k)
            return;
        collectCheapest(node.left, k, result, index);
        if (index[0] < k) {
            result[index[0]++] = node.data;
        }
        collectCheapest(node.right, k, result, index);
    }

    private void collectExpensive(BSTNode node, int k, Product[] result, int[] index) {
        if (node == null || index[0] >= k)
            return;
        collectExpensive(node.right, k, result, index);
        if (index[0] < k) {
            result[index[0]++] = node.data;
        }
        collectExpensive(node.left, k, result, index);
    }

    private Product[] shrinkIfNeeded(Product[] arr, int actualSize) {
        if (actualSize == arr.length)
            return arr;
        Product[] trimmed = new Product[actualSize];
        for (int i = 0; i < actualSize; i++)
            trimmed[i] = arr[i];
        return trimmed;
    }
}