class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        int[] q = new int[n + 1];
        int head = 0,
            tail = 0;
        q[tail++] = 0;

        for (int i = 1; i <= n; ++i) {
            long slope = s[i] + k;
            while (tail - head >= 2) {
                int a = q[head],
                    b = q[head + 1];
                if (f[b] - f[a] <= slope * (c[b] - c[a])) {
                    ++head;
                } else {
                    break;
                }
            }

            int j = q[head];
            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);

            while (tail - head >= 2) {
                int a = q[tail - 2],
                    b = q[tail - 1];
                if (
                    (f[b] - f[a]) * (c[i] - c[b]) >=
                    (f[i] - f[b]) * (c[b] - c[a])
                ) {
                    --tail;
                } else {
                    break;
                }
            }
            q[tail++] = i;
        }
        return f[n];
    }
}