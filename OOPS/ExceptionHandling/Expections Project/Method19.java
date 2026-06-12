
class BankException extends Exception {
    public BankException(String message) {
        super(message);
    }
} 

class ExceptionHandlingDemo{
	public void demoMethod19() throws BankException{
        System.out.println("This is demo method #19.");

        int amount =100, balance = 50;

        if (amount > balance) {
            throw new BankException("Insufficient funds. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }


}


class Method19{
	public static void main(String[]args) throws BankException{
		ExceptionHandlingDemo ed=new ExceptionHandlingDemo();
		ed.demoMethod19();
	}
}