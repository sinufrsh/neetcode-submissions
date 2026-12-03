class Solution {
    public int maxArea(int[] heights) {
         int store=0;
        int i=0;
            int j=heights.length-1;
            while(i<j){
               int weidth=j-i;
                int height=Math.min(heights[i],heights[j]);
                store=Math.max(store,weidth*height);
               if (heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }

             
            }
                
             return store;
        }
       
    
}
