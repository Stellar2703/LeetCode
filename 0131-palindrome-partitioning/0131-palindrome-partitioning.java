class Solution {
    List<List<String>>ans;
    int[][] palin;
    List<String> temp;
    public void f(int index,String s){
        if(index==s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int end = index;end<s.length();end++){
            if(palin[index][end]==1){
                temp.add(s.substring(index,end+1));
                f(end+1,s);
                temp.remove(temp.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        int n = s.length();
        palin = new int[n][n];
        ans = new ArrayList<>();
        temp = new ArrayList<>();
        for(int i =0;i<n;i++)palin[i][i] = 1;
        for(int l=2;l<=n;l++){
            for(int i =0;i<n-l+1;i++){
                int j = i+l-1;
                if(s.charAt(i)==s.charAt(j)){
                    if(l==2)palin[i][j]=1;
                    else palin[i][j] = palin[i+1][j-1];
                }
            }
        }
        f(0,s);
        return ans;
    }
}