class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size=nums.length;
        int[] arr=new int[size];
        int product=1;
        int zerocount=0;


       for(int num:nums){
        if(num==0){
            zerocount++;

        }else{
            product*=num;
        }
       }
       
       for(int i=0;i<size;i++){
        if(zerocount>1){
            arr[i]=0;
        }else if(zerocount==1){
            arr[i]=(nums[i]==0)?product:0;
        }else{
            arr[i]=product/nums[i];
        }
       }
        return arr;
    }
}  
