package Operations;
import java.util.Scanner;
public class mixOperators {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter integer a: ");
        int a = sc.nextInt();
        System.out.print("Enter integer b: ");
        int b = sc.nextInt();
        System.out.print("Enter integer c: ");
        int c = sc.nextInt();

        // Condition: (a + b > c) && (b != 0)
        boolean result = (a + b > c) && (b != 0);

        // Output
        System.out.println("Condition (a + b > c) && (b != 0) is: " + result);
    }
}
