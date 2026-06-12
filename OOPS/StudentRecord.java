public class StudentRecord {
    public static void main(String[] args) {
        Student s=new Student("Ramasubramaniyan", 21, 2521, "Computer Science");
        s.displayPerson();
        s.displayStudent();
    }

}

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name of the person is: " + name);
        System.out.println("Age :" + age);

    }
}
class Student  extends Person{
    int rollNo;
    String course;
    Student(String name,int age,int rollNo,String course){
        super(name, age);
        this.rollNo=rollNo;
        this.course=course;
    }
    void displayStudent(){
        System.out.println("Roll no: "+rollNo);
        System.out.println("Course: "+course);
    }

    
}