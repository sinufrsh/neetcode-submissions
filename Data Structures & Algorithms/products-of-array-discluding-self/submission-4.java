class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size=nums.length;
        int[] arr=new int[size];
        int product=1;
        
      
           int prefix=1;
           for(int i=0;i<size;i++){
            arr[i]=prefix;
            prefix*=nums[i];
           }

           int suffix=1;
           for(int i=size-1;i>=0;i--){
            arr[i]*=suffix;
            suffix*=nums[i];
           }
           return arr;
    }
}  
