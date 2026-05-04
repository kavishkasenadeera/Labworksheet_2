import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MONTH_IN_YEAR = 12;

        System.out.print("Enter loan amount : ");
        int loanAmount = input.nextInt();

        System.out.print("Enter annual interest rate : ");
        int anualinterestRate = input.nextInt();

        System.out.print("Enter number of years (period): ");
        int numberOfYears = input.nextInt();

        double monthlyInterestRate = anualinterestRate / 100.0 / MONTH_IN_YEAR;
        int numberOfPayments = numberOfYears * MONTH_IN_YEAR;

        double monthlyPayment = (loanAmount * monthlyInterestRate) / (1- Math.pow(1/(1+ monthlyInterestRate)), numberOfPayment;

        double totalPayment = monthlyPayment * numberOfPayment;

        System.out.println("MOnthly payment is "+monthlyPayment);
        System.out.println("Total payment is "+totalPayment);

    }
}
