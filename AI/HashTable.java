public class HashTable {
    private static final int BUCKET_COUNT = 11;

    private static class HashNode {
        Product product;
        HashNode next;

        HashNode(Product product) {
            this.product = product;
            this.next = null;
        }
    }

    private final HashNode[] buckets;
    private int size;

    public HashTable() {
        this.buckets = new HashNode[BUCKET_COUNT];
        this.size = 0;
    }

    private int getBucketIndex(int productId) {
        int mod = productId % BUCKET_COUNT;
        return (mod < 0) ? mod + BUCKET_COUNT : mod;
    }

    public void insert(Product product) {
        if (product == null) return;
        int index = getBucketIndex(product.productId);
        HashNode current = buckets[index];

        while (current != null) {
            if (current.product.productId == product.productId) {
                current.product = product;
                return;
            }
            current = current.next;
        }

        HashNode newNode = new HashNode(product);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;
    }

    public Product search(int productId) {
        int index = getBucketIndex(productId);
        HashNode current = buckets[index];

        while (current != null) {
            if (current.product.productId == productId) {
                return current.product;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(int productId) {
        int index = getBucketIndex(productId);
        HashNode current = buckets[index];
        HashNode prev = null;

        while (current != null) {
            if (current.product.productId == productId) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int count() {
        return size;
    }

    public void display() {
        System.out.println("=== HashTable (Count: " + size + ") ===");
        for (int i = 0; i < BUCKET_COUNT; i++) {
            System.out.print("Bucket [" + i + "]: ");
            HashNode current = buckets[i];
            if (current == null) {
                System.out.println("empty");
            } else {
                while (current != null) {
                    System.out.print(current.product);
                    if (current.next != null) {
                        System.out.print(" -> ");
                    }
                    current = current.next;
                }
                System.out.println();
            }
        }
    }
}