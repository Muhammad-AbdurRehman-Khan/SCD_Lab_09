package Task03;

public class Task3Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.charge("TX-1001", 2500.0);
        try {
            processor.charge("TX-1002", -50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught after cleanup: " + e.getMessage());
        }
    }
}
