import java.io.FileReader;
import java.io.IOException;
public class ExceptionHandlingDemo {
    
public void demoMethod4(){
        System.out.println("This is demo method #4.");
        
         String fileName1 = "C:\Users\rames\OneDrive\naan mudhalvan\PrimeFactor.txt";
         String fileName2 = "C:\Users\rames\OneDrive\naan mudhalvan\PrimeFactor.txt";
        
          FileReader reader = new FileReader(fileName1);
          FileReader re = new FileReader(fileName2);
    }

}

class Method4{
public static void main(String[] args) {
  	ExceptionHandlingDemo ed=new ExceptionHandlingDemo();
	ed.demoMethod4();
	
    }
}
