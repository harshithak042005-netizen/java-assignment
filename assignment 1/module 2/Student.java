public class Student {
    String name;
    
    public Student() {
        name = "Unknown";
    }
    
    public Student(String s) {
        name = s;
    }
    
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul");
        
        System.out.println("Student 1: " + s1.name);
        System.out.println("Student 2: " + s2.name);
    }
}
