class Solution {

    public int waysToReachStair(int k) {

        int ans = 0;

        for (int j = 0; j <= 31; j++) {

            long position = 1L << j;

            long down = position - k;

            if (down < 0 || down > j + 1) {
                continue;
            }

            ans += combination(j + 1, (int) down);
        }

        return ans;
    }

    public int combination(int n, int r) {

        r = Math.min(r, n - r);

        long result = 1;

        for (int i = 1; i <= r; i++) {

            result = result * (n - i + 1) / i;
        }

        return (int) result;
    }
}