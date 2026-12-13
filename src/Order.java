public class Order {
    public int orderId;
    public int itemCount;
    public int[] productIds;
    public String[] names;
    public int[] quantities;
    public int[] prices;

    public Order(int orderId, int[] productIds, String[] names,
            int[] quantities, int[] prices, int itemCount) {
        this.orderId = orderId;
        this.itemCount = itemCount;
        this.productIds = new int[itemCount];
        this.names = new String[itemCount];
        this.quantities = new int[itemCount];
        this.prices = new int[itemCount];
        for (int i = 0; i < itemCount; i++) {
            this.productIds[i] = productIds[i];
            this.names[i] = names[i];
            this.quantities[i] = quantities[i];
            this.prices[i] = prices[i];
        }
    }

    public void display() {
        System.out.println("Order #" + orderId);
        for (int i = 0; i < itemCount; i++)
            System.out.println("  " + names[i] + " x" + quantities[i] + " @ " + prices[i]);
    }
}