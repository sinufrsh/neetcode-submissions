
public class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;

       
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        
        Arrays.sort(indices, (a, b) ->
            Integer.compare(position[b], position[a])
        );

        
        int count = 0;
        double prevTime = 0;

       
        for (int i : indices) {

            double currentTime =
                (double) (target - position[i]) / speed[i];

            if (currentTime > prevTime) {
                count++;
                prevTime = currentTime;
            }
        }

        return count;
    }
}
