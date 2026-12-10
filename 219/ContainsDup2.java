import java.util.*;

public class ContainsDup2 {
    static class Solution {
        public boolean containsNearbyDuplicate(int[] nums, int k) {
            Map<Integer, Integer> seen = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                if (seen.containsKey(nums[i]) && i - seen.get(nums[i]) <= k) {
                    return true;
                }
                seen.put(nums[i], i);
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));
    }
}
