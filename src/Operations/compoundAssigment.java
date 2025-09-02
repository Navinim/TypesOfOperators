package Operations;
import java.util.Scanner;
public class compoundAssigment {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer (x): ");
        int x = sc.nextInt();

        System.out.println("Initial x = " + x);
        x += 5;
        System.out.println("x += 5 : " + x);
        x -= 3;
        System.out.println("x -= 3 : " + x);
        x *= 2;
        System.out.println("x *= 2 : " + x);
        x /= 4;
        System.out.println("x /= 4 : " + x);
        x %= 3;
        System.out.println("x %= 3 : " + x);
    }
}
