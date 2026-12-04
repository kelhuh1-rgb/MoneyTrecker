package Money.MoneyTrecker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

@Entity
public class Revenue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(0)
    private BigDecimal amount;


    private String comment;


    public Revenue(){

    }

    public Long getId(){
        return id;
    }

    public String getComment(){
        return comment;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setComment(String comment){
        this.comment = comment;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }
}
