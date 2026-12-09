public class Student{
    String course;//this is an instance variable
    String name;//this is an instance variable
    int age;//this is an instance variable
    int ID;//this is an instance variable
    static String university = "ABC University";//this is a static variable

    Student(String course, String name, int age, int ID){
        this.course = course;//this is a variable parameter
        this.name = name;
        this.age = age;
        setID(ID);
    }
    void setID(int ID){//this is validating before initializing the ID variable
        if (ID == 123){//this is the scope of the variable ID. The variable ID is only accessible within the setID method. It cannot be accessed outside of the setID method.
            this.ID = ID;// this is proof that in constructors we can validate the parameters before initializing the instance variables. We can also validate the parameters in the constructor itself. But it is better to validate the parameters in a separate method. This is because if we have multiple constructors, we can call the same validation method from all the constructors. This way we can avoid code duplication.
             System.out.println("Correct ID");
        } else {
            System.out.println("Invalid ID");
        }
    }
    void getDetails(){
        System.out.println("Course: " + course);//this is a method that prints the details of the student
        System.out.println("Name: " + name);//+ means we are concatenating the string with the variable
        System.out.println("Age: " + age);
        System.out.println("ID: " + String.valueOf(ID));
        System.out.println("University: " + university);
        //instance/non-static method
        // non-static methods can access both static and non-static variables and methods
        //static methods can only access static variables and methods. They cannot access non-static variables and methods.
    }
}