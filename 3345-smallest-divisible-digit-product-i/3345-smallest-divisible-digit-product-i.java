class Solution {
    public int smallestNumber(int n, int t) {
        int a=n;
        while(n<=a+10){
        int num=n;
         int product=1;
           while(num>0){
              product*=num%10;
              num= num/10;
              if(product==0) break;
           }
           if(product%t==0) return n;
           n++;
        }
        return -1;
    }
}