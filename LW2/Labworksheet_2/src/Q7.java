import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in KG: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in CM: ");
        double height = input.nextDouble();

        double bmi = weight = weight / Math.pow(height, 2);

        System.out.println("BMI is :"+bmi);
    }
}
