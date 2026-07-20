class Solution {
     public static boolean isPalindrome(int x) {
        int p = x;
        int r = 0;

        while(x>0){

            r=r*10;
           r=r+x%10;
           x= x/10;
        }
        if (p==r){
           return true;
        }
           return false;
        }  
}