
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Fix the first element
        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Step 3: Initialize two pointers
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                // Calculate sum of three elements
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    // Store the triplet
                    ans.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicate elements
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }

                } 
                else if (sum < 0) {

                    // Increase sum
                    left++;

                } 
                else {

                    // Decrease sum
                    right--;
                }
            }
        }

        return ans;
    }
}
