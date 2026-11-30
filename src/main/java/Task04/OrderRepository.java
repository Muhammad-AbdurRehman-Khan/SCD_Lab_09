package Task04;

import java.math.BigDecimal;

/** Database boundary. */
public interface OrderRepository {
    void save(BigDecimal total);
}
