class Solution {
    HashMap<String,Integer> hs;
    public int f(StringBuilder sb){
        int len = sb.length();
        int count = 1;
        int ans = 1;
        if(hs.get(sb.toString())!=-1)return hs.get(sb.toString());
        for(int i =0;i<len;i++){
            char removedChar = sb.charAt(i);
            sb.deleteCharAt(i); 
            if (hs.containsKey(sb.toString())) {
                count = 1 + f(sb); 
                ans = Math.max(count, ans);
            }
            sb.insert(i, removedChar); 
        }
        hs.put(sb.toString(),ans);
        return ans;
    }
    public int longestStrChain(String[] words) {
        hs = new HashMap<>();
        int ans = 1;
        for(String s : words)hs.put(s,-1);
        for(String s : words){
            StringBuilder sb = new StringBuilder(s);
            int temp = f(sb);
            ans = Math.max(ans,temp);
        }
        return ans;
    }
}