import java.util.*;

public class Butterfly_Pattern {
    public static void butterfly_pattern(int r, int c) {
        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                if (j <= i || j > c - i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        for (int i = 0; i < r; i++) {
            for (int j = 1; j <= c; j++) {
                if (j <= (c / 2) - i || j > (c / 2) + i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        butterfly_pattern(n, 2 * n);
    }
}
