import java.util.Scanner;

interface Person{
    void introduce();
}

class Teacher implements Person{
    String name;
    String course;

    public Teacher(String name,String course){
        this.name=name;
        this.course=course;
    }
    public void introduce(){
        System.out.println(name +  " " + course);
    }

}

class Student implements Person{
    String name;
    double grade;

    public Student(String name,double grade){
        this.name=name;
        this.grade=grade;
    }
    public void introduce(){
        System.out.println(name +  " " + grade);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String name=sc.nextLine();
        String course=sc.nextLine();

        Teacher t=new Teacher(name,course);
        t.introduce();

        String sName=sc.nextLine();
        double grade=sc.nextDouble();
        Student s=new Student(sName, grade);
        s.introduce();

    }
}