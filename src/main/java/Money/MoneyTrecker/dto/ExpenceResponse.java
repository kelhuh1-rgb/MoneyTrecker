package Money.MoneyTrecker.dto;

import java.math.BigDecimal;

public record ExpenceResponse(Long id, BigDecimal amount, String comment) {
}
