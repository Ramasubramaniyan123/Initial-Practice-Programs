import java.io.FileNotFoundException;
import java.io.FileReader;
 class ExceptionHandlingDemo {
    
public void demoMethod4() throws FileNotFoundException{
        System.out.println("This is demo method #4.");
        
         String fileName1 = "C:\\Users\\rames\\OneDrive\\Desktop\\script.xlsx";
         String fileName2 = "C:\\Users\\\rames\\OneDrive\\Desktop\\script.xlsx";
        
          FileReader reader = new FileReader(fileName1);
          FileReader re = new FileReader(fileName2);
    }

}

class Method4{
public static void main(String[] args) throws FileNotFoundException {
  	ExceptionHandlingDemo ed=new ExceptionHandlingDemo();
	ed.demoMethod4();
	
    }
}
