class Solution {
    public boolean squareIsWhite(String coordinates) { 
        char ch=coordinates.charAt(0);
        int col=coordinates.charAt(1);
        int num=  ch - 'A' + 1;
        int ans= col+num;
        if(ans%2==0) return false;
        else return true;
    }
}