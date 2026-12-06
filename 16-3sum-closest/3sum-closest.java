
class Solution {
    public int threeSumClosest(int[] nums, int target) {

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Initially take the first three elements
        int closest = nums[0] + nums[1] + nums[2];

        // Step 2: Fix one element
        for (int i = 0; i < nums.length - 2; i++) {

            // Step 3: Initialize two pointers
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                // Calculate sum of three elements
                int sum = nums[i] + nums[left] + nums[right];

                // Check whether current sum is closer
                if (Math.abs(sum - target) <
                    Math.abs(closest - target)) {

                    closest = sum;
                }

                // If exact target is found
                if (sum == target) {
                    return sum;
                }

                // If sum is smaller, increase it
                else if (sum < target) {
                    left++;
                }

                // If sum is greater, decrease it
                else {
                    right--;
                }
            }
        }

        return closest;
    }
}
