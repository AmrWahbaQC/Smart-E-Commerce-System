public class Product {
    public int productId;
    public String name;
    public String category;
    public int price;
    public int stock;

    public Product(int productId, String name, String category, int price, int stock) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String toString() {
        String status = (stock == 0) ? " [OUT OF STOCK]" : " (Stock: " + stock + ")";
        return "[" + productId + "] " + name + " | " + category + " | Price: " + price + status;
    }
}
