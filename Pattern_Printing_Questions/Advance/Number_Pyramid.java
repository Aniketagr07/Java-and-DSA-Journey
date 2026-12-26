import java.util.*;

public class Number_Pyramid {
    public static void number_pyramid(int n) {
        int a = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(a + "   ");
            }
            a++;
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        number_pyramid(n);
    }
}
