class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);

        for(int left=0;left<nums.length;left++){

            if (left > 0 && nums[left] == nums[left - 1]) {
                continue;
            }

             int right=nums.length-1;
        int mid=left+1;
        while(mid<right){
            int sum = nums[left] + nums[mid] + nums[right];
              if(sum==0){
              ans.add(List.of(nums[left],nums[right],nums[mid]));
              mid++;
              right--;
              while(mid<right && nums[mid]==nums[mid-1]){
                mid++;
              }
              while(mid<right && nums[right]==nums[right+1]){
                right--;
              }
        }else if(sum<0){
            mid++;
        }else{
            right--;
        }

        }

       
        }
       return ans;
       

    }
}
