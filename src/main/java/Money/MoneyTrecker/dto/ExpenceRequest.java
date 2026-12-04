package Money.MoneyTrecker.dto;

import java.math.BigDecimal;

public record ExpenceRequest(BigDecimal amount, String comment) {
}
