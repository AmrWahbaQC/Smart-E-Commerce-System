public class BST {
    private BSTNode root;

    public BST() {
        this.root = null;
    }

    // Order: price first, then productId. Smaller goes left.
    /// @return -1 if a < b, 1 if a > b, 0 if same product.
    public int compare(Product a, Product b) {
        if (a.price != b.price)
            return a.price < b.price ? -1 : 1;
        if (a.productId != b.productId)
            return a.productId < b.productId ? -1 : 1;
        return 0;
    }

    // ================= BST-A: Insert and Print =================
    public void insert(Product product) {
        BSTNode node = new BSTNode(product);
        BSTNode current;
        // Case 1: If the tree is empty, the new node becomes the root
        if (root == null) {
            root = node;
            return;
        }
        // Case 2: Traverse the tree starting from root to find the correct empty spot
        current = root;
        while (true) {

            if (compare(current.data, node.data) == 1) {
                // (current > new node) -> go to the LEFT subtree
                if (current.left == null) {
                    current.left = node;
                    return;
                }
                current = current.left;
            } else if (compare(current.data, node.data) == -1) {
                // (current < new node) -> go to the RIGHT subtree
                if (current.right == null) {
                    current.right = node;
                    return;
                }
                current = current.right;
            }
            // compare() == 0
            else {
                System.out.println("Same Product is exist already in Tree");
                return;
            }
        }
    }

    /// In-order Traversal (Left -> Root -> Right).
    /// Displays products sorted from CHEAPEST to MOST EXPENSIVE (Ascending).
    public void inorder(BSTNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        IO.println(root.data);
        inorder(root.right);

    }

    /// Pre-order Traversal (Root -> Left -> Right).
    public void preorder(BSTNode root) {
        if (root == null) {
            return;
        }
        IO.println(root.data);
        preorder(root.left);
        preorder(root.right);
    }

    /// Post-order Traversal (Left -> Right -> Root).
    public void postorder(BSTNode root) {
        if (root == null) {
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
        inorder(this.root);
    }

    public BSTNode getRoot() {
        return root;
    }

    // ================= BST-B: Search by Price =================
    public Product[] searchPrice(int price) {
        int matches = countPriceMatches(root, price);
        Product[] result = new Product[matches];
        int[] index = { 0 }; // shared position in the result array
        collectPriceMatches(root, price, result, index);
        return result;
    }

    // Counts the nodes whose price equals the target, skipping branches
    // that cannot contain it.
    private int countPriceMatches(BSTNode node, int price) {
        if (node == null)
            return 0;
        if (price < node.data.price)
            return countPriceMatches(node.left, price);
        if (price > node.data.price)
            return countPriceMatches(node.right, price);
        // Same price: smaller IDs with this price may be on the left,
        // bigger IDs on the right, so check both sides.
        return 1 + countPriceMatches(node.left, price) + countPriceMatches(node.right, price);
    }

    // Fills the result array in order (left, node, right), so matches come
    // out sorted by product ID.
    private void collectPriceMatches(BSTNode node, int price, Product[] result, int[] index) {
        if (node == null)
            return;
        if (price < node.data.price) {
            collectPriceMatches(node.left, price, result, index);
        } else if (price > node.data.price) {
            collectPriceMatches(node.right, price, result, index);
        } else {
            collectPriceMatches(node.left, price, result, index);
            result[index[0]] = node.data;
            index[0]++;
            collectPriceMatches(node.right, price, result, index);
        }
    }

    // Cheapest product: keep going left. Returns null if the tree is empty.
    public Product findMin() {
        if (root == null)
            return null;
        BSTNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    // Most expensive product: keep going right. Returns null if the tree is empty.
    public Product findMax() {
        if (root == null)
            return null;
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    // ================= BST-C: Delete =================
    public void delete(int price, int productId) {
        Product key = new Product(productId, "", "", price, 0);
        root = deleteHelperC(root, key);
    }

    private BSTNode deleteHelperC(BSTNode node, Product key) {
        if (node == null)
            return null;

        int cmp = compare(key, node.data);
        if (cmp < 0) {
            node.left = deleteHelperC(node.left, key);
        } else if (cmp > 0) {
            node.right = deleteHelperC(node.right, key);
        } else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;

            BSTNode successor = minNodeC(node.right);
            node.data = successor.data;
            node.right = deleteHelperC(node.right, successor.data);
        }
        return node;
    }

    private BSTNode minNodeC(BSTNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // ================= BST-D: Tree Statistics =================
    public int size() {
        return sizeRec(root);
    }
    private int sizeRec(BSTNode node) {
        if(node == null) {return 0;}
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }

    public int height() {
        return recHeight(root);
    }
    private int recHeight(BSTNode node) {
        if(node == null) {return 0;}
        int leftH = recHeight(node.left);
        int rightH = recHeight(node.right);
        return 1 + Math.max(leftH, rightH);
    }

    public int countLeaves() {
        return RecCountLeaves(root);
    }
    private int RecCountLeaves(BSTNode node) {
        if(node == null) {return 0;}
        if(node.left == null && node.right == null) {return 1;}
        return RecCountLeaves(node.left) + RecCountLeaves(node.right);
    }

    // ================= BST-E: Range and Budget =================
    public Product[] searchRange(int min, int max) {
        // TODO: BST-E
        return new Product[0];
    }

    public Product findClosest(int budget) {
        // TODO: BST-E
        return null;
    }

    // ================= Task 7: Top-K =================
    public Product[] topKCheapest(int k) {
        // TODO: Task 7
        return new Product[0];
    }

    public Product[] topKExpensive(int k) {
        // TODO: Task 7
        return new Product[0];
    }
}
