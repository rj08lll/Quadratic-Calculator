package quadracticcalc;
import java.util.Scanner;

public class QuadraticCalc {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Quadratic Calculator");
        System.out.println("Use the Equation Form: y = ax^2 + bx + c");
        System.out.println();

        //inputs
        System.out.print("Enter the value of a: ");
        double a = input.nextDouble();

        System.out.print("Enter the value of b: ");
        double b = input.nextDouble();

        System.out.print("Enter the value of c: ");
        double c = input.nextDouble();

        System.out.println();
        System.out.println("Your equation is: y = " + a + "x^2 + " + b + "x + " + c);
        System.out.println();

        //vertex calc
        double h = -b / (2 * a);
        double k = a * Math.pow(h, 2) + b * h + c;

        //x int calcs
        double discriminant = Math.pow(b, 2) - 4 * a * c;

        //y int calc
        double yIntercept = c;

        //output results
        System.out.println("----- Results -----");
        System.out.println("Vertex: (" + h + ", " + k + ")");

        if (discriminant > 0) {
            double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("X-intercepts: x = " + x1 + " and x = " + x2);
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            System.out.println("X-intercept: x = " + x);
        } else {
            System.out.println("X-intercepts: None (no real roots)");
        }

        System.out.println("Y-intercept: (0, " + yIntercept + ")");

        //end behaviours
        if (a > 0) {
            System.out.println("End Behaviour: Opens upward (y approaches + infinity as x approaches -+ infinity)");
        } else if (a < 0) {
            System.out.println("End Behaviour: Opens downward (y approaches - infinity as x approaches -+ infinity)");
        } else {
            System.out.println("Not a quadratic (a = 0)");
        }

        input.close();
    }
}