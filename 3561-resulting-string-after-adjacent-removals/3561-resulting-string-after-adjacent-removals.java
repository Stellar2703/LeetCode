class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);

        int l = 0, r = 1;

        while (r < sb.length()) {
            char left = sb.charAt(l);
            char right = sb.charAt(r);

            if (Math.abs(left - right) != 1 && Math.abs(left - right)!=25) {
                l++;
                r++;
            } else {
                sb.deleteCharAt(l);
                sb.deleteCharAt(l);

                if (l > 0) {
                    l--;
                }

                r = l + 1;
            }
        }

        return sb.toString();
    }
}