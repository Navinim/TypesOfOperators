package Operations;
import java.util.Scanner;
public class bitwiseOperators {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter integer a: ");
        int a = sc.nextInt();
        System.out.print("Enter integer b: ");
        int b = sc.nextInt();

        System.out.println("a & b : " + (a & b));  // AND
        System.out.println("a | b : " + (a | b));  // OR
        System.out.println("a ^ b : " + (a ^ b));  // XOR
        System.out.println("~a : " + (~a));        // NOT
        System.out.println("a << 1 : " + (a << 1));// Left Shift
        System.out.println("a >> 1 : " + (a >> 1));// Right Shift
    }
}
