package Money.MoneyTrecker.dto;

import java.math.BigDecimal;

public record RevenueResponse(Long id, BigDecimal amount, String comment) {
}
