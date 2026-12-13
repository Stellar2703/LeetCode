class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(i%2==0)sb.append(c);
            else sb.append((char)((c-'0')+(((s.charAt(i-1)-'a')%26))+'a'));
        }
        return sb.toString();
    }
}