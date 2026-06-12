import java.io.FileReader;
import java.io.IOException;

class ExceptionHandlingDemo {
    public void demoMethod1(){
        System.out.println("This is demo method #1.");
        
        int num1 = 10, num2 = 2;
        int num3 = num1/num2;
        System.out.println("The result is:" + num3);
        
    }

      public void demoMethod13(){
        System.out.println("This is demo method #13.");
        
        try{
            demoMethod1();
            System.out.println("Method1 invoked successfully.");
        }finally{
            System.out.println("Clean up after method1 invocation.");
        }
    }

    
    


}

class Method13 {
    public static void main(String[] args) throws IOException {
        ExceptionHandlingDemo ed = new ExceptionHandlingDemo();
        ed.demoMethod13();
    }
}
