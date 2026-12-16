class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        // Left to Right
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Right to Left
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        // Existing longest subarray + one replacement
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.min(n, left[i] + 1));
        }

        // Try connecting left and right subarrays
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                int len = left[i - 1] + 1 + right[i + 1];

                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}