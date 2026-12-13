// =====================================================================
// TASK 7: HASH TABLE  (Product lookup by ID with separate chaining)
// ---------------------------------------------------------------------
// What this class does:
//   insert(product) -> inserts a Product using bucket = productId % 11
//                      (updates reference if same ID already exists)
//   search(id)      -> returns the matching Product or null if not found
//   remove(id)      -> removes the node with this ID and returns true/false
//   count()         -> returns total number of stored products
//   display()       -> prints all buckets and chained items
//
// Private helpers:
//   getBucketIndex() -> computes non-negative bucket index using BUCKET_COUNT
//
// Rules followed: arrays and nodes only (no ArrayList/HashMap), constant
// bucket count (11), stores the exact same Product object references.
// =====================================================================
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

    // Maps productId to a bucket in [0, BUCKET_COUNT - 1].
    private int getBucketIndex(int productId) {
        int mod = productId % BUCKET_COUNT;
        return (mod < 0) ? mod + BUCKET_COUNT : mod;
    }

    // Inserts a product into its bucket chain, or updates its reference if present.
    public void insert(Product product) {
        if (product == null) {
            return;
        }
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

    // Searches for a product by ID in its corresponding bucket.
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

    // Removes a product by ID from its bucket chain.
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

    // Returns the number of products stored in the hash table.
    public int count() {
        return size;
    }

    // Displays all buckets and their chained products.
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