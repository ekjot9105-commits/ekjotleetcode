class Solution {
    public int firstMissingPositive(int[] nums) {
 int n = nums.length;

        // Step 1: Replace non-positive and >n values with 1
        boolean hasOne = false;
        for (int x : nums) {
            if (x == 1) hasOne = true;
        }
        if (!hasOne) return 1;

        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = 1;
            }
        }

        // Step 2: Use index marking
        for (int i = 0; i < n; i++) {
            int index = Math.abs(nums[i]) - 1;
            if (nums[index] > 0) nums[index] = -nums[index];
        }

        // Step 3: First positive index + 1 is the answer
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) return i + 1;
        }

        return n + 1;
    }
}
