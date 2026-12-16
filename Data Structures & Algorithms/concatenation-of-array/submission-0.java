class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans=new int[2*nums.length];
        int i=0,j=nums.length-1;
        while(i<=j){
            ans[i]=nums[i];
            i++;
        }
        int left=nums.length;
        int right=ans.length-1;
        i=0;
        while(left<=right){
            ans[left]=nums[i];
            left++;
            i++;
        }
        return ans;
    }
}