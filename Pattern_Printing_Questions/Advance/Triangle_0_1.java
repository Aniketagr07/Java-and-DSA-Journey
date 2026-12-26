import java.util.*;

public class Triangle_0_1 {
    public static void triangle_0_1(int n) {
        int a = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(a + " ");
                a = (a == 1) ? 0 : 1;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        triangle_0_1(n);
    }
}
