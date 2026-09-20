class Solution {
    public int reverseDegree(String s) {
        int product=0;
         for(int i=0;i<s.length();i++){
            int num=s.charAt(i)-'a'+1;
            int rev=27-num;
            product+=rev*(i+1);
        }
        return product;
    }
}