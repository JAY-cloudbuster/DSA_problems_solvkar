package codeforces;
import java.util.Scanner;

public class tooLongWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String word = sc.next();

            int L = word.length();

            if (L > 10) {
                System.out.println(
                    "" + word.charAt(0) + (L - 2) + word.charAt(L - 1)
                );
            } else {
                System.out.println(word);
            }
        }

        sc.close();
    }
}
