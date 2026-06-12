import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {
    public void demoMethod6() throws IOException {
        System.out.println("This is demo method #6.");

        String fileName1 = "c:\\Prakash\\nonExistentFile.txt";
        String fileName2 = "c:\\Prakash\\existentFile.txt";
        FileReader reader = new FileReader(fileName1);

    }

    public void demoMethod7() throws IOException {
        System.out.println("This is demo method #7.");

        demoMethod6();
    }

}

class Method7 {
    public static void main(String[] args) {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        try {
            ed.demoMethod7();
        } catch (IOException e) {
            System.out.println("IOException caught in main: " + e.getMessage());
        }
    }
}
