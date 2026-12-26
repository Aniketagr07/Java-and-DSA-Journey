import java.util.*;

public class Rhombus {
    public static void rhombus(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= (n * 2) - 1; j++) {
                if (j < n - i || j >= (n * 2) - i) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        rhombus(n);
    }
}
