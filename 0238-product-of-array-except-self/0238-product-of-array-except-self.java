class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int count0 = 0;
        int prodn0 = 1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0&&count0==0){
                count0++;
                prodn0 = prod;
            }else if(nums[i]==0) count0++;
            else if(count0>0 && nums[i]!=0) prodn0 *= nums[i];
            prod *=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0&&count0==1) nums[i] = prodn0;
            else if(nums[i]==0) nums[i] = prod;
            else nums[i] = (prod)/nums[i];
        }
        return nums;
    }
}