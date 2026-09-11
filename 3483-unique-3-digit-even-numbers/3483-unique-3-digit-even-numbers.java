class Solution {
    public int totalNumbers(int[] digits) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                for (int k = 0; k < digits.length; k++) {
                    if (i != j && j != k && k != i) {
                        if (digits[i] != 0) {
                            int ans = digits[i] * 100 + digits[j] * 10 + digits[k];
                            if (ans % 2 == 0) set.add(ans);
                        }
                    }
                }
            }
        }
        return set.size();
    }
}