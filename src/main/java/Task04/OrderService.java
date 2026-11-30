package Task04;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/*
 * NOTE: stand-in implementation. The Lab Manual's OrderService was not part of
 * the task sheet. Replace this with the manual's version if it differs.
 */
public class OrderService {
    private final OrderRepository repository;
    private final DiscountStrategy discount;

    public OrderService(OrderRepository repository, DiscountStrategy discount) {
        this.repository = Objects.requireNonNull(repository);
        this.discount = Objects.requireNonNull(discount);
    }

    /** Pure calculation: does not use the repository. */
    public BigDecimal calculateTotal(List<BigDecimal> prices) {
        BigDecimal subtotal = prices.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return discount.apply(subtotal);
    }

    public void placeOrder(List<BigDecimal> prices) {
        repository.save(calculateTotal(prices));
    }
}
