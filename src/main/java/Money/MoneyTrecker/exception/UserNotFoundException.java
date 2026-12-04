package Money.MoneyTrecker.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(String message){
        super(message);

    }

    public UserNotFoundException(long id){
        super("User with " +id+" id is not found");
    }
}
