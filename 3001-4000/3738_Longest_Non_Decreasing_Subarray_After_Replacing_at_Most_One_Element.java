class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n], right = new int[n];    // Run lengths ending at i / starting at i
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        int maxLeft = 1;                                // Longest non-decreasing run
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) left[i] = left[i - 1] + 1;
            maxLeft = Math.max(maxLeft, left[i]);
        }
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) right[i] = right[i + 1] + 1;
        }
        // Replace the element next to the longest run to extend it by 1 (capped at n)
        int ans = Math.min(maxLeft + 1, n);
        for (int i = 1; i <= n - 2; i++) {
            // Replace nums[i] to join the run before it and the run after it
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }
        return ans;
    }
}