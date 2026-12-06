
class Solution {
    public int maxSubArray(int[] nums) {

        // Initialize current sum and maximum sum
        int sum = 0;
        int maxSum = nums[0];

        // Traverse the array
        for (int i = 0; i < nums.length; i++) {

            // Add current element
            sum += nums[i];

            // Update maximum sum
            maxSum = Math.max(maxSum, sum);

            // Reset sum if it becomes negative
            if (sum < 0) {
                sum = 0;
            }
        }

        return maxSum;
    }
}
