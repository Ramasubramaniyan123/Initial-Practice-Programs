import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {

    public void demoMethod6() throws IOException {
        System.out.println("This is demo method #6.");

        String fileName1 = "c:\\Prakash\\nonExistentFile.txt";
        String fileName2 = "c:\\Prakash\\existentFile.txt";
        FileReader reader = new FileReader(fileName1);

    }

}

class Method6 {
    public static void main(String[] args) throws IOException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod6();

    }
}
