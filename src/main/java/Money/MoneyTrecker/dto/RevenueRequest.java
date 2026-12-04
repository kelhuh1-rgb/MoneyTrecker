package Money.MoneyTrecker.dto;

import java.math.BigDecimal;

public record RevenueRequest(BigDecimal amount, String comment) {
}
