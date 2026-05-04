import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter centimeters: ");
        double centimeters = input.nextDouble();

        double inches = centimeters / 2.54;
        int feet =(int) (inches /12);
        double remaininginches = inches % 12;

        System.out.println("Feet = " + feet);
        System.out.println("Inches = " + remaininginches);

    }
}
