public class RecentStack {
    private static final int CAPACITY = 10;
    private final int[] ids = new int[CAPACITY];
    private int top = -1;

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == CAPACITY - 1;
    }

    public int count() {
        return top + 1;
    }

    public void push(int productId) {
        if (isFull()) {
            top = -1; // Clear history before pushing when full
        }
        ids[++top] = productId;
    }

    public void display(HashTable table) {
        boolean shown = false;
        System.out.println("=== Recently Viewed Products ===");
        for (int i = top; i >= 0; i--) {
            Product product = table.search(ids[i]);
            if (product != null) {
                System.out.println(product);
                shown = true;
            }
        }
        if (!shown) {
            System.out.println("No recently viewed products.");
        }
    }
}