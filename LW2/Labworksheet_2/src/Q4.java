import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter body weight in pounds: ");
        double weight = input.nextDouble();

        double calories = weight * 19;

        System.out.println("Daily need Calories = " + calories);
    }
}
