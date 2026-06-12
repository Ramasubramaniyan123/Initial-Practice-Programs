class BankException extends Exception {
    public BankException(String message) {
        super(message);
    }
}  

class AuditException  extends BankException {
    public AuditException(String message) {
        super(message);
    }
}
class ExceptionHandlingDemo{
	public void demoMethod20() throws AuditException{
        System.out.println("This is demo method #19.");

        int amount =100, balance = 50;

        if (amount > balance) {
            throw new AuditException("Insufficient funds. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }



}


class Method20{
	public static void main(String[]args) throws AuditException{
		ExceptionHandlingDemo ed=new ExceptionHandlingDemo();
		ed.demoMethod20();
	}
}