class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        while (i < j) {
            boolean Voweli = "aeiouAEIOU".indexOf(arr[i]) != -1;
            boolean Vowelj = "aeiouAEIOU".indexOf(arr[j]) != -1;
            if (Voweli && Vowelj) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            } else if (!Voweli) {
                i++;
            } else {
                j--;
            }
        }
        return new String(arr);
    }
}