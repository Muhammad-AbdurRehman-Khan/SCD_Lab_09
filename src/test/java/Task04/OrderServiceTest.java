package Task04;

import Task04.VipDiscount;
import Task04.OrderService;
import Task04.OrderRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderServiceTest {

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {
        // Arrange: the fake repository fails the test if it is ever called.
        OrderRepository untouchable = total -> fail("Database must not be touched");
        OrderService service = new OrderService(untouchable, new VipDiscount());
        List<BigDecimal> prices = List.of(new BigDecimal("100.00"), new BigDecimal("200.00"));

        // Act
        BigDecimal total = service.calculateTotal(prices);

        // Assert
        assertEquals(new BigDecimal("270.00"), total);
    }
}
