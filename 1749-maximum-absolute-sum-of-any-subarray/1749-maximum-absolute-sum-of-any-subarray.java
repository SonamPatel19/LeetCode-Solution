class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;
        int currmin=0;
        int currmax=0;
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            currmin+=nums[i];
            currmax+=nums[i];
            min=Math.min(min,currmin);
            max=Math.max(max,currmax);
            if(currmin>0){
                currmin=0;
            }
            if(currmax<0){
                currmax=0;
            }
        }
        return Math.max(max,Math.abs(min));
    }
}