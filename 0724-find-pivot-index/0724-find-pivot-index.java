class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int sum1=0;
        for(int i=0;i<n;i++){
             int sum2=0;
            for(int j=i+1;j<n;j++){
                 sum2+=nums[j];
            }
            if(sum1==sum2){
                return i;
            }
            sum1+=nums[i];
        }
        return -1;
    }
}