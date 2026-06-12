import java.util.*;

public class Main {
    public static void main(String[] args) {
      
        int n=14;
        int i=1;
       
        while(i*i<=n){
            if(i*i==n){
                System.out.println("Yes");
                break;
            }i++;
        
        }
        if (i*i>n) {
            System.out.println("No");
        }
        
  }
}