import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {
   
  public void demoMethod15(){
        System.out.println("This is demo method #15.");
        
        try {
                int[] numbers = {1, 2, 3};
                // This line can throw an ArrayIndexOutOfBoundsException

            System.out.println(numbers[4]); 

            // This line can throw an ArithmeticException
            int result = 10 / 0; 
            System.out.println(result);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Caught an ArithmeticException: " + e.getMessage());
        } catch (Exception e) { // Generic catch block for any other exceptions
            System.out.println("Caught a generic Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
        }
        System.out.println("Program continues after exception handling.");
    }   


}

class Method15 {
    public static void main(String[] args) throws IOException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod15();
    }
}
