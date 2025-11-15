// Method Overloading 
class Student {

    // Overloaded methods (same name, different parameters)
    void info() {
        System.out.println("No details given.");
    }

    void info(String name) {
        System.out.println("Name: " + name);
    }

    void info(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}


//  Method Overriding 
class Parent {
    void message() {
        System.out.println("Message from Parent");
    }
}

class Child extends Parent {
    @Override
    void message() {
        System.out.println("Message from Child");
    }
}


//  MAIN CLASS 
public class Methodoverloadingriding {
    public static void main(String[] args) {

        // Overloading 
        Student s = new Student();
        s.info();
        s.info("Rohan");
        s.info("Riya", 15);

        // Overriding 
        Parent p = new Parent();
        Child c = new Child();

        p.message();  // parent version
        c.message();  // child version (overridden)
    }
}
