    class Solution {
            ArrayList<ArrayList<Integer>> adj;
            ArrayList<Character> arr;
            ArrayList<Integer> seen;
            int[] vis;
            char[] ans;
        public void dfs(int index,String s){
            if(vis[index]==1)return;
            arr.add(s.charAt(index));
            seen.add(index);
            vis[index]=1;
            for(int i : adj.get(index)){
                dfs(i,s);
            }
        }
        public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            adj = new ArrayList<>();
            ans = new char[s.length()];
            for(int i =0;i<s.length();i++)adj.add(new ArrayList<>());
            for(List<Integer> pair:pairs){
                adj.get(pair.get(0)).add(pair.get(1));
                adj.get(pair.get(1)).add(pair.get(0));
            }
            vis = new int[s.length()];
            for(int i =0;i<s.length();i++){
                if(vis[i]==0){
                arr = new ArrayList<>();
                seen = new ArrayList<>();
                dfs(i,s);
                Collections.sort(arr);
                Collections.sort(seen);
                for(int j =0;j<arr.size();j++){
                    ans[seen.get(j)]=arr.get(j);
                }
                }
            }
            return new String(ans);
        }
    }