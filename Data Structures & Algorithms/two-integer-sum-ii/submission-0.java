class Solution {
     public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                // Convert 0-based array indexes to 1-based indexes
                return new int[] { left + 1, right + 1 };
            } else if (sum < target) {
                // Sum is too small; move left pointer right to increase it
                left++;
            } else {
                // Sum is too large; move right pointer left to decrease it
                right--;
            }
        }

        return new int[] {}; // Guaranteed to find a solution per problem constraints
    }
}
