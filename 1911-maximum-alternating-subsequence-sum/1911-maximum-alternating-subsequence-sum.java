class Solution {
    public long f(int index, int size, int[] nums, long[][] dp) {
        if (index == nums.length) return 0;

        if (dp[index][size] != -1)
            return dp[index][size];

        long pick = (size == 0 ? nums[index] : -nums[index])
                    + f(index + 1, 1 - size, nums, dp);

        long not_pick = f(index + 1, size, nums, dp);

        return dp[index][size] = Math.max(pick, not_pick);
    }

    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[][] dp = new long[n][2];

        for (long[] row : dp)
            Arrays.fill(row, -1);

        return f(0, 0, nums, dp);
    }
}