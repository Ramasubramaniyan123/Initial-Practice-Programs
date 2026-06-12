package ExceptionHandling;
class InsufficientBankBalance extends Exception{
    String message;
    InsufficientBankBalance(String message){
        this.message=message;
    }
    public String getMessage(){
        return message;
    }
}
public class BankBalanceException  {
    public static void main(String[] args) {
        int balance=100;
        int withdaw=200;
        try{
            if(balance<withdaw){
                throw new InsufficientBankBalance("Insufficient Balance");
            }else{
                balance=balance-withdaw;
                System.out.println("Transaction Successful. Remaining Balance: "+balance);
            }
        }
        catch(InsufficientBankBalance e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Thank you for using our banking services.");
        }
    }
}