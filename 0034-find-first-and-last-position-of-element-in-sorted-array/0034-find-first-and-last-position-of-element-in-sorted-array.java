class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=checkFirst(nums,target);
        int last=checkLast(nums,target);
        return new int[]{first,last};
    }

    private int checkFirst(int[] nums,int target){
        int ans=-1;
        int left=0;
        int right=nums.length-1;

        while(left<=right){

            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                ans=mid;
                right=mid-1;
            }
            else if(nums[mid]>target){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    private int checkLast(int[] nums,int target){
        int ans=-1;
        int left=0;
        int right=nums.length-1;

        while(left<=right){

            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                ans=mid;
                left=mid+1;
            }
            else if(nums[mid]>target){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
}