class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length,idx=0;
        long sum=0;
        for(int num:nums)sum+=num;
        long ans = Integer.MAX_VALUE;
        long left = 0;
        for(int i =0;i<n-1;i++){
            left+=nums[i];
            sum-=nums[i];
            if(ans>Math.abs((left/(i+1))-(sum/(n-i-1)))){
                ans = Math.abs((left/(i+1L))-(sum/(n-i-1L)));
                idx = i;
            }
            
        }
        left+=nums[n-1];
        if(ans>(left/n)){
            System.out.println(ans+" "+(left));
            return n-1;}
        return idx;
    }
}