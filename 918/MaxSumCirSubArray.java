public class MaxSumCirSubArray {
    static class Solution {
        public int maxSubarraySumCircular(int[] nums) {
            int total = 0;
            int maxSum = nums[0], curMax = nums[0];
            int minSum = nums[0], curMin = nums[0];
            for (int i = 0; i < nums.length; i++) {
                total += nums[i];
                if (i > 0) {
                    curMax = nums[i] > curMax + nums[i] ? nums[i] : curMax + nums[i];
                    maxSum = maxSum > curMax ? maxSum : curMax;
                    curMin = nums[i] < curMin + nums[i] ? nums[i] : curMin + nums[i];
                    minSum = minSum < curMin ? minSum : curMin;
                }
            }
            int wrappedSum = total - minSum;
            return maxSum > 0 ? (maxSum > wrappedSum ? maxSum : wrappedSum) : maxSum;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.maxSubarraySumCircular(new int[]{5, -3, 5}));
    }
}
