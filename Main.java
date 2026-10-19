import java.util.*;

public class Main{
    public static void main(String[] args){
        int[] nums = {2, 3, 1, 2, 4};
        int n = nums.length;
        int leftsum = 0;
        int totalsum = 0;
        for(int num : nums){
            totalsum += num;
        }
        for(int i = 0; i < n; i++){
            int rightsum = totalsum - leftsum - nums[i];
            if(rightsum == leftsum + nums[i]){
                System.out.print(1);
                break;
            }
            
        }
        System.out.print(0);
    }
}