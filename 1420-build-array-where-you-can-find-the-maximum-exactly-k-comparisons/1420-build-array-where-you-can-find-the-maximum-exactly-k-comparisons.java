class Solution {
    long[][][] dp;
    long MOD = 1_000_000_007;
    public long f(int n, int m, int k, int max) {
        if (n == 0 && k == 0) return 1;
        if (n <= 0 || k < 0) return 0;
        if (dp[n][k][max] != -1)
            return dp[n][k][max];
        long count = 0;
        for (int i = 1; i <= m; i++) {
            if (max < i)
                count = (count + f(n - 1, m, k - 1, i)) % MOD;
            else
                count = (count + f(n - 1, m, k, max)) % MOD;
        }
        return dp[n][k][max] = count;
    }
    public int numOfArrays(int n, int m, int k) {
        dp = new long[n + 1][k + 1][m + 1];
        for (long[][] arr : dp)
            for (long[] a : arr)
                Arrays.fill(a, -1);
        return (int) f(n, m, k, 0);
    }
}