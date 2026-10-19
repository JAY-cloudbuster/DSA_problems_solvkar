import java.util.*;

public class Rumb{

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int t = input.nextInt();

        while (t-- > 0) {
            int n = input.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = input.nextInt();
            }

            if (canSort(arr)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    public static boolean canSort(int[] arr) {

        ArrayList<Integer> wrong = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) {
                wrong.add(i);
            }
        }

        int left = 0;
        int right = wrong.size() - 1;

        while (left <= right) {

            int leftIndex = wrong.get(left);
            int rightIndex = wrong.get(right);

            if (arr[leftIndex] != rightIndex + 1 ||
                arr[rightIndex] != leftIndex + 1) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}