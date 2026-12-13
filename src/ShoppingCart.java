public class ShoppingCart {
    public static class CartNode {
        public int productId;
        public int quantity;
        public CartNode next;

        public CartNode(int productId, int quantity) {
            this.productId = productId;
            this.quantity = quantity;
            this.next = null;
        }
    }

    private CartNode head;
    private int itemCount;

    public ShoppingCart() {
        this.head = null;
        this.itemCount = 0;
    }

    public CartNode getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int count() {
        return itemCount;
    }

    public boolean containsProduct(int productId) {
        CartNode current = head;
        while (current != null) {
            if (current.productId == productId) return true;
            current = current.next;
        }
        return false;
    }

    public int getQuantityInCart(int productId) {
        CartNode current = head;
        while (current != null) {
            if (current.productId == productId) return current.quantity;
            current = current.next;
        }
        return 0;
    }

    public boolean addItem(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            System.out.println("Invalid product or quantity.");
            return false;
        }

        CartNode current = head;
        while (current != null) {
            if (current.productId == product.productId) {
                if (current.quantity + quantity > product.stock) {
                    System.out.println("Insufficient stock! Available: " + product.stock + ", In cart: " + current.quantity);
                    return false;
                }
                current.quantity += quantity;
                return true;
            }
            current = current.next;
        }

        if (quantity > product.stock) {
            System.out.println("Insufficient stock! Available: " + product.stock);
            return false;
        }

        CartNode newNode = new CartNode(product.productId, quantity);
        newNode.next = head;
        head = newNode;
        itemCount++;
        return true;
    }

    public boolean removeItem(int productId) {
        CartNode current = head;
        CartNode prev = null;

        while (current != null) {
            if (current.productId == productId) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                itemCount--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public void clear() {
        head = null;
        itemCount = 0;
    }

    public void display(HashTable table) {
        if (isEmpty()) {
            System.out.println("Shopping cart is empty.");
            return;
        }
        System.out.println("=== Shopping Cart ===");
        CartNode current = head;
        int total = 0;
        while (current != null) {
            Product p = table.search(current.productId);
            if (p != null) {
                int subtotal = p.price * current.quantity;
                total += subtotal;
                System.out.println("[" + p.productId + "] " + p.name + " x" + current.quantity + " @ " + p.price + " = " + subtotal);
            }
            current = current.next;
        }
        System.out.println("Total: " + total);
    }
}