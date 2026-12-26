class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
           int n=nums2.length;
           int[] arr=new int[n];
           for(int i=0;i<n;i++){
               arr[i]=-1;
           }

           Stack<Integer>s=new Stack<>();
           for(int i=n-1;i>=0;i--){
             while(!s.isEmpty() && s.peek()<=nums2[i]){
                 s.pop();
             }
              if(!s.isEmpty()){
                 arr[i]=s.peek();
              }
               s.push(nums2[i]);
           }
            HashMap<Integer,Integer>map=new HashMap<>();
            for(int i=0;i<nums2.length;i++){
                map.put(nums2[i],i);
            }
            int[] res=new int[nums1.length];

           for(int i=0;i<nums1.length;i++){
                res[i]=arr[map.get(nums1[i])];
           }
           return res;
    }
}