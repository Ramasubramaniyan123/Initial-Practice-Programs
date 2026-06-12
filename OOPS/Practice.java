public class Practice {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Alice", 85.5f);
        Student s2 = new Student();
        Student s3 = new Student(s1);

        System.out.println("Student 1: ID=" + s1.id + ", Name=" + s1.name + ", Marks=" + s1.marks);
        System.out.println("Student 2: ID=" + s2.id + ", Name=" + s2.name + ", Marks=" + s2.marks);
        System.out.println("Student 3: ID=" + s3.id + ", Name=" + s3.name + ", Marks=" + s3.marks);
    }
}

class Student {
    int id;
    String name;
    float marks;

    Student(int id, String name, float marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Student() {
    // this.id = 0;
    // this.name = "Unknown";
    // this.marks = 0.0f;
    // }
    Student() {
        this(123, "Ramasubramaniyan", 92.8f);
    }

    Student(Student other) {
        this.id = other.id;
        this.name = other.name;
        this.marks = other.marks;
    }

}
