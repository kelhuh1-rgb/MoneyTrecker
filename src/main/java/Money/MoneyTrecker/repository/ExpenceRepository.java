package Money.MoneyTrecker.repository;

import Money.MoneyTrecker.model.Expence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenceRepository extends JpaRepository<Expence, Long> {
}
