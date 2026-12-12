class Solution {
    public long maxProduct(int[] nums) {
        long neg = 0,zero = 0,max=0;
        int a=0,b=0;
        for(int i =0;i<nums.length;i++){
            int num = nums[i] > 0 ? nums[i] : -nums[i];
            if(num==0)zero++;
            if(num>a){
                b = a;
                a=num;
            }
            else if(num>b){
                b=num;
            }
        }
        if(nums.length-zero<=1)return 0;
        System.out.println(a);
        System.out.println(b);
        long ans = 100000*(a*1L)*b;
        return ans>0 ? ans : -ans;
    }
}