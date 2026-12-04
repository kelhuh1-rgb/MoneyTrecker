package Money.MoneyTrecker.exception;

public class BalanceNotFoundException extends RuntimeException {
    public BalanceNotFoundException(String message) {
        super(message);
    }

    public BalanceNotFoundException(long id){
        super("Balance with " +id+" id is not found");
    }
}
