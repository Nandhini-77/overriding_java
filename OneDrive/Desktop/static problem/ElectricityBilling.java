```java
class Consumer {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Consumer(int number, double consumption) {
        consumerNumber = number;
        units = consumption;
    }

    void displayDetails() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + calculateBill(units));
        System.out.println("-------------------------");
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
}

public class ElectricityBilling {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("INITIAL ELECTRICITY BILL");
        System.out.println("========================");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        // Revising electricity rate
        Consumer.pricePerUnit = 7.00;

        System.out.println("\nAFTER RATE REVISION");
        System.out.println("===================");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        System.out.println("Bill for 250 units: Rs." +
                Consumer.calculateBill(250));
    }
}
```