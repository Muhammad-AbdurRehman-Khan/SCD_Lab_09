package Task04;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** VIP customers get 10% off. */
public class VipDiscount implements DiscountStrategy {
    private static final BigDecimal PAYABLE_RATE = new BigDecimal("0.90");

    @Override
    public BigDecimal apply(BigDecimal subtotal) {
        return subtotal.multiply(PAYABLE_RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
