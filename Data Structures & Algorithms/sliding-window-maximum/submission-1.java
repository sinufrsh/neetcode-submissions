
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> deque = new ArrayDeque<>();

        int[] result = new int[nums.length - k + 1];

        int index = 0;

        for (int r = 0; r < nums.length; r++) {

            int l = r - k + 1;

           
            while (!deque.isEmpty() &&
                   deque.peekFirst() < l) {
                deque.pollFirst();
            }

            
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] < nums[r]) {
                deque.pollLast();
            }

           
            deque.offerLast(r);

        
            if (r >= k - 1) {
                result[index++] = nums[deque.peekFirst()];
            }
        }

        return result;
    }
}

