package Money.MoneyTrecker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Balance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(0)
    private BigDecimal amount;

    private Currency currency;

    public Balance(){

    }

    public Long getId(){
        return id;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public Currency getCurrency(){
        return currency;
    }

    public void setId(long id){
        this.id = id;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setCurrency(Currency currency){
        this.currency = currency;

    }

}
