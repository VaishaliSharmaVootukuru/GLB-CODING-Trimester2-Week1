
public class CountPrimes {
    static class Solution {
        public int countPrimes(int n) {
            if (n <= 2) return 0;
            boolean[] isPrime = new boolean[n];
            for (int i = 0; i < isPrime.length; i++) {
                isPrime[i] = true;
            }
            isPrime[0] = isPrime[1] = false;
            for (int i = 2; i * i < n; i++) {
                if (isPrime[i]) {
                    for (int j = i * i; j < n; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
            int count = 0;
            for (boolean prime : isPrime) {
                if (prime) count++;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countPrimes(10));
    }
}

