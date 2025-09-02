package Operations;
import java.util.Scanner;
public class logicalOprators {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter boolean value for x (true/false): ");
        boolean x = sc.nextBoolean();
        System.out.print("Enter boolean value for y (true/false): ");
        boolean y = sc.nextBoolean();

        System.out.println("x && y : " + (x && y));
        System.out.println("x || y : " + (x || y));
        System.out.println("!x : " + (!x));
        System.out.println("!y : " + (!y));
    }
}
