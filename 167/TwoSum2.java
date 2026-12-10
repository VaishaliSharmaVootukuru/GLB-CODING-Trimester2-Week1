import java.util.*;

public class TwoSum2 {
    static class Solution {
        public int[] twoSum(int[] numbers, int target) {
            int left = 0, right = numbers.length - 1;
            while (left < right) {
                int sum = numbers[left] + numbers[right];
                if (sum == target) return new int[]{left + 1, right + 1};
                else if (sum < target) left++;
                else right--;
            }
            return new int[]{};
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(java.util.Arrays.toString(sol.twoSum(new int[]{2, 7, 11, 15}, 9)));
    }
}
