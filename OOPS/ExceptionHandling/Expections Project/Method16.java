import java.io.FileReader;
import java.io.IOException;
class InsufficientFundsException extends Exception{
    InsufficientFundsException(){
        
    }
}

class ExceptionHandlingDemo {
   
  
 public void demoMethod16() throws InsufficientFundsException{
        System.out.println("This is demo method #16.");
        
        int amount =100, balance = 50;
        
        if (amount > balance) {
            throw new InsufficientFundsException();
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }
}

class Method16 {
    public static void main(String[] args) throws InsufficientFundsException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod16();
    }
}
