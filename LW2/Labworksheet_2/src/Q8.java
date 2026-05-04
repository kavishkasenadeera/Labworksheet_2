import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double volume = (4.0 /3)*3.14* Math.pow(radius,3);

        System.out.println("The volume of the sphere is "+volume);
    }
}
