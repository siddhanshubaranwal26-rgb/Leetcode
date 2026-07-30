class Solution {
    public boolean isPalindrome(String s) {
        String lower=s.toLowerCase();
        String str=lower.replaceAll("[^a-zA-Z0-9]", "");
        int n=str.length()-1;
        int i=0;
          boolean res=true;
        while(i<n){
            if (str.charAt(i) != str.charAt(n)) {
                return false;
            }
            i++;
            n--;
        }return true;
        
    }
}