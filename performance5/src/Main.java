import java.util.*;


abstract class Login {
    protected int accessCount = 0;


    public void accessCourse(String course) throws Exception {
        if (accessCount >= 2) {
            throw new Exception("Access denied: access limit exceeded");
        }
        accessCount++;
        System.out.println("Access granted");
    }
}


class SelfEnrollment extends Login {
    @Override
    public void accessCourse(String course) throws Exception {
        super.accessCourse(course);
    }
}


class ScholarshipEnrollment extends Login {
    @Override
    public void accessCourse(String course) throws Exception {
        super.accessCourse(course);
    }
}


public class Main {
    private static final String DEFAULT_PASSWORD = "LearnOOP";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Login> enrollments = new HashMap<>();
        enrollments.put("Self", new SelfEnrollment());
        enrollments.put("Scholarship", new ScholarshipEnrollment());

        for (int i = 0; i < 3; i++) {
            System.out.print("Want to access a course? (Yes/No): ");
            String wantAccess = sc.nextLine();

            if (!wantAccess.equalsIgnoreCase("Yes")) {
                break;
            }

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (!password.equals(DEFAULT_PASSWORD)) {
                System.out.println("Access denied: invalid password\n");
                break;
            }

            System.out.print("Method (Self-Enrollment/ScholarshipEnrollment): ");
            String method = sc.nextLine();

            if (!enrollments.containsKey(method)) {
                System.out.println("Access denied: unauthorized method\n");
                continue;
            }

            System.out.print("Course: ");
            String course = sc.nextLine();

            try {
                Login selected = enrollments.get(method);
                selected.accessCourse(course);
                System.out.println();
            } catch (Exception e) {
                System.out.println(e.getMessage() + "\n");
            }
        }
    }
}