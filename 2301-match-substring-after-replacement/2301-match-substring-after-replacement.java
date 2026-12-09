class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> mp  =new HashMap<>();
        for(char[] c : mappings)mp.computeIfAbsent(c[0],_->(new HashSet())).add(c[1]);
        int n = s.length();
        if(n<sub.length())return false;
        for(int i =0;i<n;i++){
            int l = i;
            int r = 0;
            while(r<sub.length() && l<n){
                char c = s.charAt(l); 
                char t = sub.charAt(r);
                boolean contains = mp.containsKey(t) && mp.get(t).contains(c);;
                if(c==t || contains ){
                    // System.out.print(c+" "+t);
                    l++;
                    r++;
                }
                else{
                    break;
                }
            }
            // System.out.println();
            if(r==sub.length())return true;
        }
        return false;
    }
}