import java.io.FileReader;
import java.io.IOException;
class ExceptionHandlingDemo {
    
public void demoMethod5(){
        System.out.println("This is demo method #5.");
        
         String fileName1 = "c:\\Prakash\\nonExistentFile.txt";
        String fileName2 = "c:\\Prakash\\existentFile.txt";

        try{
          FileReader reader = new FileReader(fileName1);
          //FileReader re = new FileReader(fileName2);	
	reader.close();
	}
	catch(IOException e){
		System.out.println("IOException Occured:"+e.getMessage());
	}
    }

}

class Method5{
public static void main(String[] args) {
  	ExceptionHandlingDemo ed=new ExceptionHandlingDemo();
	ed.demoMethod5();
	
    }
}
