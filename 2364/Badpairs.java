import java.util.*;

public class Badpairs {
    static class Solution {
        public long countBadPairs(int[] nums) {
            long n = nums.length;
            long totalPairs = n * (n - 1) / 2;
            long goodPairs = 0;
            Map<Integer, Integer> counts = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int diff = nums[i] - i;
                int c = counts.getOrDefault(diff, 0);
                goodPairs += c;
                counts.put(diff, c + 1);
            }
            return totalPairs - goodPairs;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countBadPairs(new int[]{4, 1, 3, 3}));
    }
}
