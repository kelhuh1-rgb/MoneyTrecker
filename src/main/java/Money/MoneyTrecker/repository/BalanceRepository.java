package Money.MoneyTrecker.repository;

import Money.MoneyTrecker.model.Balance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BalanceRepository extends JpaRepository<Balance, Long> {
}
