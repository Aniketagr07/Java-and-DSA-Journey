import java.util.*;

public class Inverted_Half_Pyramid_With_No {
    public static void inverted_half_pyramid_with_no(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.:- ");
        int n = sc.nextInt();
        inverted_half_pyramid_with_no(n);
    }
}
