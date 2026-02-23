package exception;

public class InvalidTransactionTypeException extends Exception{
    public  InvalidTransactionTypeException(String message){
        super(message);
    }
}
