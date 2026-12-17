class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        if (n > 1) {
            left[1] = 2;
        }
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        if (n > 1) {
            right[n - 2] = 2;
        }
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = Math.min(n, 2);
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(left[i], right[i]));
        }

        if (n >= 2) {
            ans = Math.max(ans, right[1] + 1);
            ans = Math.max(ans, left[n - 2] + 1);
        }

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long diff = span / 2;
                int leftCount = 1;
                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == diff) {
                    leftCount = left[i - 1];
                }

                int rightCount = 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == diff) {
                    rightCount = right[i + 1];
                }

                ans = Math.max(ans, leftCount + 1 + rightCount);
            }
        }

        return ans;
    }
}
