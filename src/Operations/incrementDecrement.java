package Operations;
import java.util.Scanner;
public class incrementDecrement {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer (n): ");
        int n = sc.nextInt();

        System.out.println("Original n: " + n);
        System.out.println("Pre-increment (++n): " + (++n));
        System.out.println("Post-increment (n++): " + (n++));
        System.out.println("After post-increment: " + n);
        System.out.println("Pre-decrement (--n): " + (--n));
        System.out.println("Post-decrement (n--): " + (n--));
        System.out.println("After post-decrement: " + n);
    }
}
