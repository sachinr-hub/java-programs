
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Type your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Their sum is: " + (a + b));
        sc.close();
    }
}
