class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }

        boolean[] isPrime = sieve(n);
        int[] dp = new int[n];
        int ans = 1;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (isPrime[i - j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }

    private boolean[] sieve(int limit) {
        boolean[] prime = new boolean[limit + 1];
        if (limit >= 2) {
            java.util.Arrays.fill(prime, true);
            prime[0] = false;
            prime[1] = false;
        }

        for (int p = 2; p * p <= limit; p++) {
            if (prime[p]) {
                for (int multiple = p * p; multiple <= limit; multiple += p) {
                    prime[multiple] = false;
                }
            }
        }
        return prime;
    }
}
