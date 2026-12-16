import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Longest non-decreasing subarray ending at i
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int maxLen = 1;
        for (int i = 0; i < n; i++) {
            // Base case: no replacement needed for current segment
            maxLen = Math.max(maxLen, left[i]);

            // Extend the subarray ending at i by modifying index i + 1
            if (i + 1 < n) {
                maxLen = Math.max(maxLen, left[i] + 1);
            }

            // Extend the subarray starting at i by modifying index i - 1
            if (i - 1 >= 0) {
                maxLen = Math.max(maxLen, right[i] + 1);
            }

            // Replace nums[i] to merge left[i - 1] and right[i + 1]
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return maxLen;
    }
}
