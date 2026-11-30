package Task02;

import java.math.BigDecimal;

public class Task2Main {
    public static void main(String[] args) {
        System.out.println("Valid: "
                + new BankTransfer("PK-001", "PK-002", new BigDecimal("500.00")));

        System.out.println("\n--- Attempt 1: negative amount ---");
        try {
            new BankTransfer("PK-001", "PK-002", new BigDecimal("-100.00"));
        } catch (IllegalArgumentException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("\n--- Attempt 2: null account (left uncaught) ---");
        System.out.flush();
        new BankTransfer(null, "PK-002", new BigDecimal("100.00"));
    }
}
