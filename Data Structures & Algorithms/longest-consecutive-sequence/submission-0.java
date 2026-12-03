class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);

        }
         int max=0;
        for(int num:set){
            if(!set.contains(num-1)){
                 int cnt=1;int currentsum=num;
                while(set.contains(currentsum+1)){
                    currentsum++;
                    cnt++;

                }
               max=Math.max(cnt,max);
            }
             
        }
        return max;
    }
}
