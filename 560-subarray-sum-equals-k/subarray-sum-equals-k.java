
class Solution {
    public int subarraySum(int[] nums, int k) {

        // Stores prefix sum and its frequency
        HashMap<Integer, Integer> map = new HashMap<>();

        // Initially prefix sum 0 occurs once
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        // Traverse the array
        for (int i = 0; i < nums.length; i++) {

            // Calculate prefix sum
            sum += nums[i];

            // Check if sum - k exists
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            // Update frequency of current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
