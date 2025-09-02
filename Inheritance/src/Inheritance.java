
class User{
    String name, email;

    void showDashboard(){
        System.out.println("Welcome to the user dashboard!!");
    }
}

class Student extends User{
    void enrollCourse(String courseName){
        System.out.println(name + " enrolled in course " + courseName);
    }
    void showDashboard() {
        System.out.println("Welcome to the Student Dashboard, " + name);
    }
}

class instructor extends User{
    void createCourse(String courseName){
        System.out.println(name + " created a new course " + courseName);
    }
    void showDashboard() {
        System.out.println("Welcome to the instructor Dashboard, " + name);
    }

}
public class Inheritance {
    public static void main(String[] args) {
        Student s=new Student();
        s.name="Ullash";
        s.email="jsak@gmail.com";
        s.showDashboard();
        s.enrollCourse("Java Php");

        User u=new User();
        u.showDashboard();

        instructor i=new instructor();
        i.name="Sartho";
        i.email="sartho@gmail.com";
        i.createCourse("OOP");
        i.showDashboard();
    }
}