import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        int x1, x2;

        System.out.print("a: ");
        a = sc.nextInt();

        System.out.print("b: ");
        b = sc.nextInt();

        System.out.print("c: ");
        c = sc.nextInt();

        x1 = (-b + (int)Math.sqrt((b*b)-(4*a*c))) / (2*a);
        x2 = (-b - (int)Math.sqrt((b*b)-(4*a*c))) / (2*a);

        System.out.println("x1: " + x1);
        System.out.println("x2: " + x2);
    }
}