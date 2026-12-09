public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Computer Science", "Alice", 20, 123);
        Student student2 = new Student("Mathematics", "Bob", 22, 456);
        student1.getDetails();//student1 is calling getDetails method to print the details of student1
        student2.getDetails();//a static method can be called by the object or the class.
        //Student.getDetails();//a static method can be called by the object or the class.
        // a non-static method can only be called by the object of the class. It cannot be called by the class itself.
    }
}
