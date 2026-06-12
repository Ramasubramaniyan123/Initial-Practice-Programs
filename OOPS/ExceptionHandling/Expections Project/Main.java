 class Father{
static void treat(){
System. out.println("Treat for everyone.");
}

}
class Child extends Father{

 static void treat(){
System.out.println("Treat for classmates");
}

}

class Main{
public static void main(String[]args){
Father c=new Child();
c.treat();

}

}

