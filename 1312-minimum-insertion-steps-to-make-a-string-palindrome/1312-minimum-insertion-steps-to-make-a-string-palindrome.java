class Solution {
    
    public int f(int i,int j,String s){
        if(i>j)return 0;
        int pick = Integer.MAX_VALUE;
        int not_pick = Integer.MAX_VALUE;
        if(dp[i][j]!=-1)return dp[i][j];
        if(s.charAt(i)==s.charAt(j)){
            pick = f(i+1,j-1,s);
        }
        else{
            not_pick = Math.min(1+f(i+1,j,s),1+f(i,j-1,s));
        }
        return dp[i][j]=Math.min(pick,not_pick);
    }
    int [][] dp;
    public int minInsertions(String s) {
        int n=s.length();
        dp = new int[n][n];
        for(int[] ar:dp)Arrays.fill(ar,-1);
       return f(0,s.length()-1,s) ;
    }
}