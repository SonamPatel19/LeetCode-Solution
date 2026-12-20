class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if(m*k>n) return -1;
        int left=0;
        int right=0;
        for(int i:bloomDay){
            left=Math.min(left,i);
            right=Math.max(right,i);
        }
         int ans=-1;

         while(left<=right){
            int mid=left+(right-left)/2;

            if(check(bloomDay,mid,m,k)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
         }
        return ans;
    }
    private boolean check(int[] bloomDay,int mid,int m,int k){
          int flower=0;
          int bouquets=0;
          for(int i=0;i<bloomDay.length;i++){
              if(bloomDay[i]<=mid){
                flower++;
              }
              if(flower==k){
                bouquets++;
                flower=0;
              }
              if(bloomDay[i]>mid){
                flower=0;
              }
          }
          return bouquets>=m;
    }
}