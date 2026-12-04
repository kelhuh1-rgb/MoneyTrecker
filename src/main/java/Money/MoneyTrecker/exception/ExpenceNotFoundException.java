package Money.MoneyTrecker.exception;

public class ExpenceNotFoundException extends RuntimeException {
    public ExpenceNotFoundException(String message) {
        super(message);
    }
    public ExpenceNotFoundException(Long id){
        super("Expence with " + id + " id is not found");
    }
}
