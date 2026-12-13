import java.util.Scanner;

public class Main {

    public static int product_ID = 1000;
    public static int order_ID = 5000;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==== Welcome to the Smart E-Commerce System! ====");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    displayAdminMenu(input);
                    break;

                case 2:
                    displayCustomerMenu(input);
                    break;

                case 3:
                    System.out.println("Thank you for using Smart E-Commerce System!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }

    // ID Generation

    public static int generateProductId() {
        return ++product_ID;
    }

    public static int generateOrderId() {
        return ++order_ID;
    }

    // Admin Menu

    public static void displayAdminMenu(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product");
            System.out.println("4. Display Product Tree");
            System.out.println("5. Display Tree Statistics");
            System.out.println("6. Process Next Order");
            System.out.println("7. View Dashboard");
            System.out.println("8. Back to Main Menu");

            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Add Product selected.");
                    break;

                case 2:
                    System.out.println("Remove Product selected.");
                    break;

                case 3:
                    System.out.println("Update Product selected.");
                    break;

                case 4:
                    System.out.println("Display Product Tree selected.");
                    break;

                case 5:
                    System.out.println("Tree Statistics selected.");
                    break;

                case 6:
                    System.out.println("Process Next Order selected.");
                    break;

                case 7:
                    System.out.println("Dashboard selected.");
                    break;

                case 8:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Customer Menu

    public static void displayCustomerMenu(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Browse Products (Ascending)");
            System.out.println("2. Browse Products (Descending)");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Search Product by Exact Price");
            System.out.println("5. Search Products by Price Range");
            System.out.println("6. Recommend Products");
            System.out.println("7. Add Product to Cart");
            System.out.println("8. Remove Product from Cart");
            System.out.println("9. View Shopping Cart");
            System.out.println("10. Place Order (Checkout)");
            System.out.println("11. View Recently Viewed Products");
            System.out.println("12. Back to Main Menu");

            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Browse Ascending selected.");
                    break;

                case 2:
                    System.out.println("Browse Descending selected.");
                    break;

                case 3:
                    System.out.println("Search by ID selected.");
                    break;

                case 4:
                    System.out.println("Exact Price Search selected.");
                    break;

                case 5:
                    System.out.println("Price Range Search selected.");
                    break;

                case 6:
                    System.out.println("Product Recommendations selected.");
                    break;

                case 7:
                    System.out.println("Add to Cart selected.");
                    break;

                case 8:
                    System.out.println("Remove from Cart selected.");
                    break;

                case 9:
                    System.out.println("View Cart selected.");
                    break;

                case 10:
                    System.out.println("Checkout selected.");
                    break;

                case 11:
                    System.out.println("Recently Viewed Products selected.");
                    break;

                case 12:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}