class Product {

    int productId;
    String productName;
    double price;

    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
    }

    Product(int id, String name, double amount) {
        productId = id;
        productName = name;
        price = amount;
    }

    void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Final Price: Rs." + calculateFinalPrice(price));
        System.out.println("-------------------------");
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }
}

public class ProductInventory {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);

        System.out.println("PRODUCT DETAILS - INITIAL TAX");
        System.out.println("=============================");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Changing tax percentage
        Product.taxPercentage = 12.0;

        System.out.println("\nAFTER TAX REVISION");
        System.out.println("==================");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        System.out.println("Final price for Rs.10000: Rs." +
                Product.calculateFinalPrice(10000));
    }
}