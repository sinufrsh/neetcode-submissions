class Solution {

    public boolean canFinish(int[] piles, int h, int k) {

        long totalHours = 0;

        for (int pile : piles) {
            long hours = (pile + k - 1) / k;
            totalHours += hours;
        }

        return totalHours <= h;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (canFinish(piles, h, mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}