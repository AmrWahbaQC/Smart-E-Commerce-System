import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StoreService store = new StoreService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== SMART E-COMMERCE SYSTEM ===");
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("0. Exit");
            System.out.print("Choose role: ");
            int role = readInt(sc);

            if (role == 0) {
                System.out.println("Goodbye!");
                break;
            } else if (role == 1) {
                adminMenu(store, sc);
            } else if (role == 2) {
                customerMenu(store, sc);
            } else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }

    private static void adminMenu(StoreService store, Scanner sc) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Price");
            System.out.println("4. Update Product Stock");
            System.out.println("5. Display Tree & Statistics");
            System.out.println("6. Process Next Pending Order");
            System.out.println("7. View Dashboard");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            int choice = readInt(sc);

            if (choice == 0) break;
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Price: ");
                    int price = readInt(sc);
                    System.out.print("Stock: ");
                    int stock = readInt(sc);
                    store.addProduct(name, cat, price, stock);
                    break;
                case 2:
                    System.out.print("Product ID to remove: ");
                    store.removeProduct(readInt(sc));
                    break;
                case 3:
                    System.out.print("Product ID: ");
                    int idP = readInt(sc);
                    System.out.print("New Price: ");
                    store.updateProductPrice(idP, readInt(sc));
                    break;
                case 4:
                    System.out.print("Product ID: ");
                    int idS = readInt(sc);
                    System.out.print("New Stock: ");
                    store.updateProductStock(idS, readInt(sc));
                    break;
                case 5:
                    store.displayTreeAndStats();
                    break;
                case 6:
                    store.processNextOrder();
                    break;
                case 7:
                    store.viewDashboard();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void customerMenu(StoreService store, Scanner sc) {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Browse Products (Ascending Price)");
            System.out.println("2. Browse Products (Descending Price)");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Search Product by Exact Price");
            System.out.println("5. Filter Products by Price Range");
            System.out.println("6. Recommend Closest to Budget");
            System.out.println("7. Top-K Cheapest Products");
            System.out.println("8. Top-K Most Expensive Products");
            System.out.println("9. Add to Cart");
            System.out.println("10. Remove from Cart");
            System.out.println("11. View Cart");
            System.out.println("12. Checkout (Place Order)");
            System.out.println("13. View Recently Viewed Products");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            int choice = readInt(sc);

            if (choice == 0) break;
            switch (choice) {
                case 1:
                    store.browseAscending();
                    break;
                case 2:
                    store.browseDescending();
                    break;
                case 3:
                    System.out.print("Product ID: ");
                    store.searchById(readInt(sc));
                    break;
                case 4:
                    System.out.print("Exact Price: ");
                    store.searchByExactPrice(readInt(sc));
                    break;
                case 5:
                    System.out.print("Min Price: ");
                    int min = readInt(sc);
                    System.out.print("Max Price: ");
                    int max = readInt(sc);
                    store.filterByPriceRange(min, max);
                    break;
                case 6:
                    System.out.print("Target Budget: ");
                    store.recommendClosest(readInt(sc));
                    break;
                case 7:
                    System.out.print("Enter K: ");
                    store.recommendTopKCheapest(readInt(sc));
                    break;
                case 8:
                    System.out.print("Enter K: ");
                    store.recommendTopKExpensive(readInt(sc));
                    break;
                case 9:
                    System.out.print("Product ID: ");
                    int idAdd = readInt(sc);
                    System.out.print("Quantity: ");
                    int qty = readInt(sc);
                    store.addToCart(idAdd, qty);
                    break;
                case 10:
                    System.out.print("Product ID to remove: ");
                    store.removeFromCart(readInt(sc));
                    break;
                case 11:
                    store.viewCart();
                    break;
                case 12:
                    store.checkout();
                    break;
                case 13:
                    store.viewRecentHistory();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine(); // consume newline
        return val;
    }
}