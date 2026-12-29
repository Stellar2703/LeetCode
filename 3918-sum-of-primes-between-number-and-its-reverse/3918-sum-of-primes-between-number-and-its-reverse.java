class Solution {
    static boolean[] isPrime;
    static {
        isPrime = new boolean[1001];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i < 1001; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < 1001; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }
    public int rev(int n){
        int a=0;
        while(n>0){
            a=a*10+n%10;
            n/=10;
        }
        return a;
    }
    public int sumOfPrimesInRange(int n) {
        int rev = rev(n);
        int st = Math.min(n,rev),end=Math.max(n,rev);
        int ans=0;
        for(int i =st;i<=end;i++){
            if(isPrime[i])ans+=i;
        }
        return ans;
    }
}