import java.util.*;

public class Diamond {
    public static void diamond(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < (i * 2) + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = n; i > 0; i--) {
            for (int j = 1; j < n - i + 1; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < (i * 2) - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        diamond(n);
    }
}
