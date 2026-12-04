package Money.MoneyTrecker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;

@Entity
@Valid
public class Expence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(0)
    private BigDecimal amount;

    @NotBlank
    private String comment;

    public Expence(){

    }

    public Long getId(){
        return id;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public String getComment(){
        return comment;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setComment(String comment){
        this.comment = comment;
    }



}
