package Money.MoneyTrecker.exception;

public class RevenueNotFoundException extends RuntimeException {
    public RevenueNotFoundException(String message) {
        super(message);
    }

    public RevenueNotFoundException(Long id){
        super("Revenue with " + id + " id is not found");
    }
}
