import java.util.Scanner;

public class  SecondSmallest{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int d=sc.nextInt();

int secondMin;
        if (a<=b &&a<=c&&a<=d) {
            if (b<=c&&b<=d){
                secondMin = b;}
            else if (c <= b && c <= d){
                secondMin = c;}
            else{
                secondMin = d;}
        }
        else if (b<=a&&b<=c&&b<= d) {
            if (a <= c && a <= d){
                secondMin = a;}
            else if (c <= a && c <= d){
                secondMin = c;}
            else{
                secondMin = d;}
        }
          else if (c <= a && c <= b && c <= d) {
            if (a <= b && a <= d){
                secondMin = a;}
            else if (b <= a && b <= d){
                secondMin = b;}
            else{
                secondMin = d;}
        }
        
        else {
            if (a <= b && a <= c){
                secondMin = a;}
            else if (b <= a && b <= c){
                secondMin = b;}
            else{
                secondMin = c;}
        }

        System.out.println(secondMin);
    }
}
