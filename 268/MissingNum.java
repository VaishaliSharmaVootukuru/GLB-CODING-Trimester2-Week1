public class MissingNum {
    static class Solution {
        public int missingNumber(int[] nums) {
            int n = nums.length;
            int expectedSum = n * (n + 1) / 2;
            int actualSum = 0;
            for (int num : nums) actualSum += num;
            return expectedSum - actualSum;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.missingNumber(new int[]{3, 0, 1}));
    }
}
