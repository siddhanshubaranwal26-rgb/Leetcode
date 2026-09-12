class Solution {
    public boolean validDigit(int n, int x) {
        int c=0;
        int i=0;
        int t=0;
        while(n>=10){
            i=n%10;
            n=n/10;
            if(i==x) {
                 t=1;
            }
            
        }
       if(t==1&& n!=x) return true;
       else return false;
    }
}