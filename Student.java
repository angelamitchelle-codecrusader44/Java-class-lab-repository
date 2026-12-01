public class Student{
    static String name = "Sean";
    int ID = 12345;
    String email = "sean@example.com";

    public static void main(String[] args) {
        Student student = new Student();
        System.out.println("Name: " + name);
        System.out.println("ID: " + student.ID);
        System.out.println("Email: " + student.email);
    }
}