import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {
    public void demoMethod6() throws IOException {
        System.out.println("This is demo method #6.");

        String fileName1 = "c:\\Prakash\\nonExistentFile.txt";
        String fileName2 = "c:\\Prakash\\existentFile.txt";
        FileReader reader = new FileReader(fileName1);

    }

     public void demoMethod10() throws IOException{
        System.out.println("This is demo method #10.");
        
        try{
            demoMethod6();
        }catch(IOException e){
            System.out.println("An I/O error occurred: " + e.getMessage());
            throw e;
            // You can log the error, prompt the user, or take other recovery actions.            
        }
    }
    


}

class Method10 {
    public static void main(String[] args) throws IOException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod10();
    }
}
