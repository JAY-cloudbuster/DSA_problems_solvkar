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
    public int maxSubArray(int[] nums){
        int currentSum = nums[0];
        int maxSum = nums[0];

        for(int i =  1; i < nums.length; i++){
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}

//The core idea
//As you move through the array, ask one question:
//
//  Should I continue adding to my current subarray, or start a new one here?
//- If your current sum is negative, carrying it forward hurts your next sum. Start fresh.
//- Otherwise, keep adding the next number to your current sum.
//- Track the largest sum you have seen.