
// class Solution {

//     public boolean f(int i, int j, int diff, String s1, String s2) {

//         if (i == s1.length() && j == s2.length()) {
//             return diff == 0;
//         }

//         if (i > s1.length() || j > s2.length()) {
//             return false;
//         }

//         // Decode numbers from s1
//         if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

//             int num = 0;

//             for (int k = i; k < s1.length() &&
//                  k < i + 3 &&
//                  Character.isDigit(s1.charAt(k)); k++) {

//                 num = num * 10 + (s1.charAt(k) - '0');

//                 if (f(k + 1, j, diff + num, s1, s2))
//                     return true;
//             }
//         }

//         // Decode numbers from s2
//         if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

//             int num = 0;

//             for (int k = j; k < s2.length() &&
//                  k < j + 3 &&
//                  Character.isDigit(s2.charAt(k)); k++) {

//                 num = num * 10 + (s2.charAt(k) - '0');

//                 if (f(i, k + 1, diff - num, s1, s2))
//                     return true;
//             }
//         }

//         // Match letters
//         if (i < s1.length() && j < s2.length() &&
//             Character.isLetter(s1.charAt(i)) &&
//             Character.isLetter(s2.charAt(j))) {

//             if (diff == 0 && s1.charAt(i) == s2.charAt(j)) {
//                 if (f(i + 1, j + 1, diff, s1, s2))
//                     return true;
//             }
//         }

//         // Consume a letter from s2
//         if (diff > 0 && j < s2.length() &&
//             Character.isLetter(s2.charAt(j))) {

//             if (f(i, j + 1, diff - 1, s1, s2))
//                 return true;
//         }

//         // Consume a letter from s1
//         if (diff < 0 && i < s1.length() &&
//             Character.isLetter(s1.charAt(i))) {

//             if (f(i + 1, j, diff + 1, s1, s2))
//                 return true;
//         }

//         return false;
//     }

//     public boolean possiblyEquals(String s1, String s2) {
//         return f(0, 0, 0, s1, s2);
//     }
// }



class Solution {

    Integer[][][] dp;
    int OFFSET = 1000;

    public boolean f(int i, int j, int diff,
                     String s1, String s2) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + OFFSET] != null)
            return dp[i][j][diff + OFFSET] == 1;

        boolean ans = false;

        // Decode numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (f(k + 1, j, diff + num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // Decode numbers from s2
        if (!ans && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (f(i, k + 1, diff - num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // Match letters
        if (!ans && diff == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            ans = f(i + 1, j + 1, diff, s1, s2);
        }

        // Consume a letter from s2
        if (!ans && diff > 0 &&
            j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            ans = f(i, j + 1, diff - 1, s1, s2);
        }

        // Consume a letter from s1
        if (!ans && diff < 0 &&
            i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            ans = f(i + 1, j, diff + 1, s1, s2);
        }

        dp[i][j][diff + OFFSET] = ans ? 1 : 0;

        return ans;
    }

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Integer[s1.length() + 1]
                       [s2.length() + 1][2001];

        return f(0, 0, 0, s1, s2);
    }
}
