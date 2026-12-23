// class Solution {
//     public int minInsertions(String s) {
//         int n = s.length();
//         int[][] dp = new int[n][n];
//         for(int i = n-1; i >= 0; i--) {
//             int[] a1 = new int[n];
//             int[] a2 = new int[n];
//             for(int j = i+1; j < n; j++) {
//                 int pick = Integer.MAX_VALUE;
//                 int not_pick = Integer.MAX_VALUE;

//                 if(s.charAt(i) == s.charAt(j)) {
//                     pick = dp[i+1][j-1];
//                 }
//                 else {
//                     not_pick = Math.min(
//                         1 + dp[i+1][j],
//                         1 + dp[i][j-1]
//                     );
//                 }

//                 dp[i][j] = Math.min(pick, not_pick);
//             }
//         }
//         return dp[0][n-1];
//     }
// }

class Solution {
    public int minInsertions(String s) {
        int n = s.length();

        int[] prev = new int[n];
        int[] curr = new int[n];

        for (int i = n-1; i >= 0; i--) {

            for (int j = i+1; j < n; j++) {

                int pick = Integer.MAX_VALUE;
                int not_pick = Integer.MAX_VALUE;

                if (s.charAt(i) == s.charAt(j)) {
                    pick = prev[j-1];
                }
                else {
                    not_pick = 1 + Math.min(
                        prev[j],
                        curr[j-1]
                    );
                }

                curr[j] = Math.min(pick, not_pick);
            }

            prev = curr.clone();
        }

        return prev[n-1];
    }
}