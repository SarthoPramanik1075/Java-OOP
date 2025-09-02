
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter your semester GPA: ");
        double gpa = scanner.nextDouble();

        System.out.print("Enter your tuition fee : ");
        double tuitionFee = scanner.nextDouble();


        double waiverPercentage = 0;

        if (gpa >= 3.5 && gpa <= 3.74) {
            waiverPercentage = 10;
        } else if (gpa >= 3.75 && gpa <= 3.89) {
            waiverPercentage = 20;
        } else if (gpa >= 3.9 && gpa <= 3.99) {
            waiverPercentage = 40;
        } else if (gpa == 4.0) {
            waiverPercentage = 50;
        }


        double waiverAmount = (waiverPercentage / 100) * tuitionFee;

        System.out.println("Waiver amount: " + waiverAmount + " Taka");
        System.out.println(+waiverPercentage + "% of " + tuitionFee + " Taka");
    }
}