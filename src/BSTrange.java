import org.w3c.dom.Node;

public class BSTrange {
    private int nextSlot; // next free position in the result array

    // All products with min <= price <= max, in ascending price order.
    public Product[] searchRange(int min, int max) {
        int count = countRange(root, min, max);
        Product[] result = new Product[count];
        nextSlot = 0;
        fillRange(root, min, max, result);
        return result;
    }

    // Counts the products in range inside the subtree under 'current'.
    private int countRange(Node current, int min, int max) {
        if (current == null) // empty spot: nothing to count
            return 0;

        int price = current.product.price;
        int total = 0;
        // Only visit the left side if it can hold prices >= min.
        if (price >= min)
            total += countRange(current.left, min, max);

        // Check the current node itself.
        if (price >= min && price <= max)
            total++;

        // Only visit the right side if it can hold prices <= max.
        if (price <= max)
            total += countRange(current.right, min, max);

        return total;
    }

    // Stores the products in range into 'result', in ascending price order.
    private void fillRange(Node current, int min, int max, Product[] result) {
        if (current == null) // empty spot: nothing to store
            return;

        int price = current.product.price;

        if (price >= min)
            fillRange(current.left, min, max, result);

        if (price >= min && price <= max) {
            result[nextSlot] = current.product; // put it in the next free slot
            nextSlot++; // move to the following slot
        }

        if (price <= max)
            fillRange(current.right, min, max, result);
    }

    // The product whose price is nearest to the budget.
    // Returns null if the tree is empty.
    public Product findClosest(int budget) {
        Product best = null;
        Node current = root;

        while (current != null) {
            Product p = current.product;

            // Keep the better of (best so far, this product).
            if (best == null || isBetter(p, best, budget))
                best = p;

            // Walk toward where the budget would sit in the tree.
            // "<=" goes left on equal prices, so the lowest ID is reached.
            if (budget <= p.price)
                current = current.left;
            else
                current = current.right;
        }
        return best;
    }

    // True if product a should replace product b as the closest to the budget.
    private boolean isBetter(Product a, Product b, int budget) {
        int distA = Math.abs(a.price - budget);
        int distB = Math.abs(b.price - budget);

        if (distA != distB) // 1) closer wins
            return distA < distB;
        if (a.price != b.price) // 2) equal distance: lower price wins
            return a.price < b.price;
        return a.productId < b.productId; // 3) equal price: lower ID wins
    }

}
