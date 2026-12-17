```java
class Customer {

    String customerName;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String name) {
        customerName = name;
        cartProducts = 0;
    }

    void addProduct(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println("-------------------------");
    }

    static void displayTotalProducts() {
        System.out.println("Total Products in All Carts: " + totalProducts);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {

        Customer c1 = new Customer("Nandhini");
        Customer c2 = new Customer("Rahul");
        Customer c3 = new Customer("Priya");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        System.out.println("SHOPPING CART DETAILS");
        System.out.println("=====================");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        Customer.displayTotalProducts();
    }
}
```