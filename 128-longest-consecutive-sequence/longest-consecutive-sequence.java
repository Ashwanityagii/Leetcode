
class Solution {
    public int longestConsecutive(int[] nums) {

        // Create HashSet
        HashSet<Integer> set = new HashSet<>();

        // Store all elements in HashSet
        for (int num : nums) {
            set.add(num);
        }

        int maxLen = 0;

        // Traverse the HashSet
        for (int num : set) {

            // Check if num is the starting point
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Count consecutive numbers
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                // Update maximum length
                maxLen = Math.max(maxLen, count);
            }
        }

        return maxLen;
    }
}
