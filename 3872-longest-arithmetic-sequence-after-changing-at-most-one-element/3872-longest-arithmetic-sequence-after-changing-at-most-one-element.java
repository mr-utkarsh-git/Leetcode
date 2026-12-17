class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int m = n - 1;

        int[] diff = new int[m];
        int[] left = new int[m];
        int[] right = new int[m];

        for (int i = 0; i < m; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        left[0] = 1;

        for (int i = 1; i < m; i++) {
            left[i] = 1;

            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            right[i] = 1;

            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int maxRun = 1;

        for (int i = 0; i < m; i++) {
            maxRun = Math.max(maxRun, left[i]);
        }

        int ans = Math.min(n, maxRun + 2);

        for (int i = 1; i < n - 1; i++) {
            int gap = nums[i + 1] - nums[i - 1];

            if (gap % 2 != 0) {
                continue;
            }

            int d = gap / 2;

            int l = 0;
            int r = 0;

            if (i >= 2 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            if (i + 1 < m && diff[i + 1] == d) {
                r = right[i + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return ans;
    }
}