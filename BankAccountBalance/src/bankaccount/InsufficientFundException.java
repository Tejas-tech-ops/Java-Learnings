package bankaccount;

public class InsufficientFundException extends Exception{

    private String message;

    public InsufficientFundException(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }

}
