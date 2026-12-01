package codeforces;
import java.util.*;

public class Bitplusplus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int X = 0;

        for (int i = 0; i < n; i++) {
            String input = sc.next();

            if (input.equals("X++") || input.equals("++X")) {
                X++;
            }
            else if (input.equals("X--") || input.equals("--X")) {
                X--;
            }
        }

        System.out.println(X);
        sc.close();
    }
}
