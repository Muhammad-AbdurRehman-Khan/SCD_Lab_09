package Task02;

import Task02.BankTransfer;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BankTransferTest {

    @Test
    void constructor_rejectsZeroAndNegativeAmounts() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankTransfer("A", "B", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> new BankTransfer("A", "B", new BigDecimal("-1")));
    }

    @Test
    void constructor_rejectsNulls() {
        assertThrows(NullPointerException.class,
                () -> new BankTransfer(null, "B", BigDecimal.ONE));
        assertThrows(NullPointerException.class,
                () -> new BankTransfer("A", null, BigDecimal.ONE));
        assertThrows(NullPointerException.class,
                () -> new BankTransfer("A", "B", null));
    }
}
