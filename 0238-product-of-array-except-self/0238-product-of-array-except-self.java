class Solution {
    public int[] productExceptSelf(int[] nums) {
        int m = 1;
        boolean is = false;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){ is = true;count++;continue;}
            m*=nums[i];
        }
        if(is == true){
            for(int i=0;i<nums.length;i++){
                if(count>1){
                    nums[i] = 0;
                }else if(count==1){
                    if(nums[i]==0) nums[i]=m;
                    else nums[i] = 0;
                }
            }
        }else{
            for(int i=0;i<nums.length;i++){
                nums[i] = m/nums[i];
            }
        }
        return nums;
    }
}