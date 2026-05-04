import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal (P): ");
        double P = input.nextDouble();

        System.out.print("Enter Rate (R): ");
        double R = input.nextDouble();

        System.out.print("Enter Year (Y): ");
        int Y = input.nextInt();

        double amount=P* Math.pow((1+(R/100)), Y);
        System.out.println("The amount is "+amount);
    }
}
