
public class MaxSubArr {
    static class Solution {
        public int maxSubArray(int[] nums) {
            int maxSum = nums[0], curSum = nums[0];
            for (int i = 1; i < nums.length; i++) {
                curSum = nums[i] > curSum + nums[i] ? nums[i] : curSum + nums[i];
                maxSum = maxSum > curSum ? maxSum : curSum;
            }
            return maxSum;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }
}

