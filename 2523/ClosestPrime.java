import java.util.*;

public class ClosestPrime {
    static class Solution {
        public int[] closestPrimes(int left, int right) {
            if (right < 2) return new int[]{-1, -1};
            boolean[] isPrime = new boolean[right + 1];
            for (int i = 0; i < isPrime.length; i++) {
                isPrime[i] = true;
            }
            isPrime[0] = isPrime[1] = false;
            for (int i = 2; i * i <= right; i++) {
                if (isPrime[i]) {
                    for (int j = i * i; j <= right; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
            List<Integer> primes = new ArrayList<>();
            for (int i = left < 2 ? 2 : left; i <= right; i++) {
                if (isPrime[i]) primes.add(i);
            }
            if (primes.size() < 2) return new int[]{-1, -1};
            int minDiff = Integer.MAX_VALUE;
            int[] res = {-1, -1};
            for (int i = 0; i < primes.size() - 1; i++) {
                int diff = primes.get(i + 1) - primes.get(i);
                if (diff < minDiff) {
                    minDiff = diff;
                    res[0] = primes.get(i);
                    res[1] = primes.get(i + 1);
                }
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(java.util.Arrays.toString(sol.closestPrimes(10, 19)));
    }
}
