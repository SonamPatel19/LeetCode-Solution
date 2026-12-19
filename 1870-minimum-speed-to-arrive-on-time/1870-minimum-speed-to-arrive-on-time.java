class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
            int n=dist.length;
            int left=1;
             int ans=-1;
            int right=(int)1e7;
            while(left<=right){
                 int mid=left+(right-left)/2;

                 if(check(dist,hour,mid)){
                     ans=mid;
                     right=mid-1;
                 }
                 else{
                     left=mid+1;
                 }
            }
        return ans;
    }
     private boolean check(int[] dist,double hour,int mid){
            double time=0.0;
            for(int i=0;i<dist.length;i++){
                double t=(double)dist[i]/mid;
                if(i!=dist.length-1){
                     time+=Math.ceil(t);
                }
                else{
                    time+=t;
                }
            }
            return time<=hour;
     }
}