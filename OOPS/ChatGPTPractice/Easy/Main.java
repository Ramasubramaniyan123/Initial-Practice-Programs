package Easy;
class Person{
    String name;
    int age;
    void displayDetails(){
        System.out.println("Name is: "+name);
        System.out.println("Age is:"+age);
    }
}
class Student extends Person{
    String stuId;
    void displayStudentDetails(){
        System.out.println("Student ID: "+stuId);
    }
}
class Main{
    public static void main(String[] args) {
        Student s=new Student();
        s.name="Arjun";
        s.age=20;
        s.stuId="STU123";
        s.displayDetails();;
        s.displayStudentDetails();
    }
}