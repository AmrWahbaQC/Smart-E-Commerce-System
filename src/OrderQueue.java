public class OrderQueue {
    public static final int CAPACITY = 5;
    private Order[] items = new Order[CAPACITY];
    private int front = 0;
    private int rear = -1;
    private int count = 0;

    public boolean isFull() {
        return count == CAPACITY;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int count() {
        return count;
    }

    public boolean enqueue(Order o) {
        if (isFull()) return false;
        rear = (rear + 1) % CAPACITY;
        items[rear] = o;
        count++;
        return true;
    }

    public Order dequeue() {
        if (isEmpty()) return null;
        Order o = items[front];
        items[front] = null;
        front = (front + 1) % CAPACITY;
        count--;
        return o;
    }

    public boolean containsProduct(int productId) {
        for (int i = 0; i < count; i++) {
            Order o = items[(front + i) % CAPACITY];
            for (int j = 0; j < o.itemCount; j++) {
                if (o.productIds[j] == productId) return true;
            }
        }
        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }
        for (int i = 0; i < count; i++) {
            items[(front + i) % CAPACITY].display();
        }
    }
}