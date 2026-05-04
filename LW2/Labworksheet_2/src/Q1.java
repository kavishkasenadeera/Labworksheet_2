import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A:");
        double a = sc.nextDouble();

        System.out.println("Enter B:");
        double b = sc.nextDouble();

        System.out.println("Enter C:");
        double c = sc.nextDouble();

        double resultA = Math.sqrt((b*b)+(4*a*c));
        System.out.println("result is = " + resultA);

        System.out.print("Enter X: ");
        double X = sc.nextDouble();
        System.out.print("Enter Y: ");
        double Y = sc.nextDouble();

        double resultB = Math.sqrt(X + (4 * Math.pow(Y, 3)));
        System.out.println("result is = " + resultB);

        //3
        double resultC = Math.cbrt(X * Y);
        System.out.println(" Cube root of (X*Y) = " + resultC);


        //4
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        double area = Math.PI * r * r;
        System.out.println(" Area of circle = " + area);

    }
}
