class Solution {
    public int minimumAverageDifference(int[] nums) {
        int mine = Integer.MAX_VALUE;
        long x = 0;
        long y = 0;
        int ind = 0;
        for(int i=0;i<nums.length;i++){
            y+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            x+=nums[i];
            y-=nums[i];
            long de = nums.length-i-1;
            if(de==0)
                de=1;
            int diff = (int)Math.abs((x/(i+1))-(y/de));
            System.out.print(diff+" ");
            if(diff<mine){
                mine = diff;
                ind = i;
            }
        }
        return ind;
    }
}