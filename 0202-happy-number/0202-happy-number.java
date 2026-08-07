class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);

            int sq = 0;
            while (n > 0) {
                int d = n % 10;
                sq += d * d;
                n /= 10;
            }
            n = sq;
        }

        return n == 1;
    }
}