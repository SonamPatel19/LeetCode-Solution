class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int left=0;
        int sum=0;
        for(int capacity:weights){
            sum+=capacity;
            left=Math.max(left,capacity);
        }
         
         int ans=left;
        int right=sum;
        while(left<=right){
            int mid=left+(right-left)/2;

            if(checkCapacity(weights,mid,days)){
                ans=mid;
                right=mid-1;
            }
            else{
                 left=mid+1;
            }
        }
         return ans;
    }
    private boolean checkCapacity(int[] weights,int mid,int days){
           int time=1;
           int sum=0;
           for(int i=0;i<weights.length;i++){
               sum+=weights[i];
               if(sum>mid){
                 time++;
                 sum=weights[i];
               }
           }
           return time<=days;
    }
}