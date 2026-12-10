public class Goodpairs {
    static class Solution {
        public int numIdenticalPairs(int[] nums) {
            int[] count = new int[101];
            int res = 0;
            for (int num : nums) {
                res += count[num]++;
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.numIdenticalPairs(new int[]{1, 2, 3, 1, 1, 3}));
    }
}
