/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectstack;

/**
 *
 * @author ASUS
 */
public class RecentStack {
     private static final int CAPACITY = 10;
    private final int[] ids = new int[CAPACITY];
    private int top = -1; // index of the last ID, -1 means empty

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == CAPACITY - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(int productId) {
        if (isFull()) {
            top = -1; // clear the whole history
        }
        ids[++top] = productId;
    }

    // Shows newest to oldest without removing anything
    public void display(ProductHashTable table) {
        boolean shown = false;

        for (int i = top; i >= 0; i--) {
            Product product = table.search(ids[i]);
            if (product != null) { // skip deleted products
                System.out.println(product);
                shown = true;
            }
        }

        if (!shown) {
            System.out.println("No recently viewed products.");
        }
    }}
    
  /*  # Recently Viewed Products (RecentStack) Tests

Setup for each test: restart the program, then add the products the test needs (IDs start at 1001).

| # | Steps | Expected result | Pass/Fail |
|---|-------|-----------------|-----------|
| 1 | View recent history before any search | "No recently viewed products." | |
| 2 | Add 1 product, search ID 1001 as customer, view history | Shows 1001 | |
| 3 | Add 2 products, search 1001 then 1002 | Shows 1002, then 1001 | |
| 4 | Search 1001 twice | 1001 appears twice | |
| 5 | Search 1001, then search missing ID 9999 | History still shows only 1001 | |
| 6 | Add 10 products, search each once | 10 entries, 1010 first, 1001 last | |
| 7 | After test 6, add an 11th product and search it | Only 1011 is shown | |
| 8 | Search 1001 and 1002, remove 1002, view history | Only 1001 is shown | |
| 9 | Search 1001, remove it, view history | "No recently viewed products." | |
| 10 | View history twice in a row | Same output both times | |
}
*/