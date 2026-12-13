public class StoreService {
    private final BST catalog;
    private final HashTable productTable;
    private final ShoppingCart cart;
    private final OrderQueue orderQueue;
    private final RecentStack recentHistory;

    private int nextProductId = 1001;
    private int nextOrderId = 5001;

    public StoreService() {
        this.catalog = new BST();
        this.productTable = new HashTable();
        this.cart = new ShoppingCart();
        this.orderQueue = new OrderQueue();
        this.recentHistory = new RecentStack();
    }

    // ==================== ADMIN OPERATIONS ====================
    public Product addProduct(String name, String category, int price, int stock) {
        if (price <= 0 || stock < 0) {
            System.out.println("Error: Price must be positive and stock cannot be negative.");
            return null;
        }
        Product p = new Product(nextProductId++, name, category, price, stock);
        catalog.insert(p);
        productTable.insert(p);
        System.out.println("Added: " + p);
        return p;
    }

    public boolean removeProduct(int productId) {
        Product p = productTable.search(productId);
        if (p == null) {
            System.out.println("Error: Product ID " + productId + " not found.");
            return false;
        }
        if (cart.containsProduct(productId)) {
            System.out.println("Error: Cannot remove product; it is currently in the customer's cart.");
            return false;
        }
        if (orderQueue.containsProduct(productId)) {
            System.out.println("Error: Cannot remove product; it is part of a pending order.");
            return false;
        }

        catalog.delete(p.price, p.productId);
        productTable.remove(productId);
        System.out.println("Product [" + productId + "] removed successfully.");
        return true;
    }

    public boolean updateProductPrice(int productId, int newPrice) {
        if (newPrice <= 0) {
            System.out.println("Error: Price must be a positive whole number.");
            return false;
        }
        Product p = productTable.search(productId);
        if (p == null) {
            System.out.println("Error: Product ID " + productId + " not found.");
            return false;
        }
        // Delete from BST with old price, update price, re-insert to preserve BST order
        catalog.delete(p.price, p.productId);
        p.price = newPrice;
        catalog.insert(p);
        System.out.println("Updated price: " + p);
        return true;
    }

    public boolean updateProductStock(int productId, int newStock) {
        if (newStock < 0) {
            System.out.println("Error: Stock cannot be negative.");
            return false;
        }
        Product p = productTable.search(productId);
        if (p == null) {
            System.out.println("Error: Product ID " + productId + " not found.");
            return false;
        }
        p.stock = newStock;
        System.out.println("Updated stock: " + p);
        return true;
    }

    public void displayTreeAndStats() {
        System.out.println("=== Product Catalog Tree Structure ===");
        catalog.display();
        System.out.println("--- Tree Statistics ---");
        System.out.println("Total Products (Size): " + catalog.size());
        System.out.println("Tree Height (Levels):  " + catalog.height());
        System.out.println("Leaf Nodes Count:      " + catalog.countLeaves());
    }

    public void processNextOrder() {
        Order next = orderQueue.dequeue();
        if (next == null) {
            System.out.println("No pending orders to process.");
            return;
        }
        System.out.println("Processing order...");
        next.display();
        System.out.println("Order #" + next.orderId + " completed!");
    }

    public void viewDashboard() {
        System.out.println("================ STORE DASHBOARD ================");
        System.out.println("Catalog Products (BST):   " + catalog.size());
        System.out.println("Indexed Products (Hash):  " + productTable.count());
        System.out.println("Pending Orders (Queue):   " + orderQueue.count() + " / " + OrderQueue.CAPACITY);
        System.out.println("Active Cart Items:        " + cart.count());
        System.out.println("Recent History Entries:   " + recentHistory.count());
        System.out.println("--- Pending Orders ---");
        orderQueue.display();
        System.out.println("=================================================");
    }

    // ==================== CUSTOMER OPERATIONS ====================
    public void browseAscending() {
        System.out.println("=== Products (Cheapest to Most Expensive) ===");
        catalog.inorder();
    }

    public void browseDescending() {
        System.out.println("=== Products (Most Expensive to Cheapest) ===");
        catalog.displayDescending();
    }

    public Product searchById(int productId) {
        Product p = productTable.search(productId);
        if (p == null) {
            System.out.println("Product ID " + productId + " not found.");
            return null;
        }
        recentHistory.push(productId);
        System.out.println("Found: " + p);
        return p;
    }

    public void searchByExactPrice(int price) {
        Product[] matches = catalog.searchPrice(price);
        if (matches.length == 0) {
            System.out.println("No products found with price " + price);
            return;
        }
        System.out.println("=== Products with Price " + price + " ===");
        for (Product p : matches) System.out.println(p);
    }

    public void filterByPriceRange(int min, int max) {
        Product[] matches = catalog.searchRange(min, max);
        if (matches.length == 0) {
            System.out.println("No products found between " + min + " and " + max);
            return;
        }
        System.out.println("=== Products between " + min + " and " + max + " ===");
        for (Product p : matches) System.out.println(p);
    }

    public void recommendClosest(int budget) {
        Product p = catalog.findClosest(budget);
        if (p == null) {
            System.out.println("Catalog is empty.");
        } else {
            System.out.println("Closest product to budget " + budget + ": " + p);
        }
    }

    public void recommendTopKCheapest(int k) {
        Product[] list = catalog.topKCheapest(k);
        if (list.length == 0) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("=== Top " + list.length + " Cheapest Products ===");
        for (Product p : list) System.out.println(p);
    }

    public void recommendTopKExpensive(int k) {
        Product[] list = catalog.topKExpensive(k);
        if (list.length == 0) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("=== Top " + list.length + " Most Expensive Products ===");
        for (Product p : list) System.out.println(p);
    }

    public void addToCart(int productId, int quantity) {
        Product p = productTable.search(productId);
        if (p == null) {
            System.out.println("Product ID " + productId + " not found.");
            return;
        }
        if (cart.addItem(p, quantity)) {
            System.out.println("Added to cart: " + p.name + " (x" + quantity + ")");
        }
    }

    public void removeFromCart(int productId) {
        if (cart.removeItem(productId)) {
            System.out.println("Removed product [" + productId + "] from cart.");
        } else {
            System.out.println("Product [" + productId + "] is not in the cart.");
        }
    }

    public void viewCart() {
        cart.display(productTable);
    }

    public boolean checkout() {
        if (cart.isEmpty()) {
            System.out.println("Checkout failed: Cart is empty.");
            return false;
        }
        if (orderQueue.isFull()) {
            System.out.println("Checkout failed: Pending order queue is full (Max 5).");
            return false;
        }

        int count = cart.count();
        int[] ids = new int[count];
        String[] names = new String[count];
        int[] quantities = new int[count];
        int[] prices = new int[count];
        Product[] productsRef = new Product[count];

        // Step 1: Validate entire cart before changing anything
        ShoppingCart.CartNode current = cart.getHead();
        int idx = 0;
        while (current != null) {
            Product p = productTable.search(current.productId);
            if (p == null || p.stock < current.quantity) {
                System.out.println("Checkout failed: Insufficient stock for product ID " + current.productId);
                return false;
            }
            productsRef[idx] = p;
            ids[idx] = p.productId;
            names[idx] = p.name;
            quantities[idx] = current.quantity;
            prices[idx] = p.price;
            idx++;
            current = current.next;
        }

        // Step 2: Reserve stock, enqueue order, and clear cart
        for (int i = 0; i < count; i++) {
            productsRef[i].stock -= quantities[i];
        }

        Order order = new Order(nextOrderId++, ids, names, quantities, prices, count);
        orderQueue.enqueue(order);
        cart.clear();

        System.out.println("Order placed successfully!");
        order.display();
        return true;
    }

    public void viewRecentHistory() {
        recentHistory.display(productTable);
    }
}