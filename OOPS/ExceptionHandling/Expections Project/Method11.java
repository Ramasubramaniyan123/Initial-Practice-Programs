import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {
     public void demoMethod1(){
        System.out.println("This is demo method #1.");
        
        int num1 = 10, num2 = 2;
        int num3 = num1/num2;
        System.out.println("The result is:" + num3);
        
    }

     public void demoMethod11(){
        System.out.println("This is demo method #11.");
        
        try{
            demoMethod1();
            System.out.println("Method1 invoked successfully.");
        }catch(ArithmeticException  ae){
            System.out.println("An I/O error occurred: " + ae.getMessage());
            // You can log the error, prompt the user, or take other recovery actions.
        }finally{
            System.out.println("Clean up after method1 invocation.");
        }
    }
    
    


}

class Method11 {
    public static void main(String[] args) throws IOException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod11();
    }
}
