class Solution{
    public static int lengthOfLongestSubstring(String s) {
        String temp = "";
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            char d = s.charAt(i);

            while (temp.contains(String.valueOf(d))) {
                temp = temp.substring(1);
            }

            temp += d;
            max = Math.max(max, temp.length());
        }

        return max;
    }
}