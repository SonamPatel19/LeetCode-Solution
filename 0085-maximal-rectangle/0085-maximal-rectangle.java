class Solution {
    public int maximalRectangle(char[][] matrix) {
        int rows=matrix.length;
        int cols=matrix[0].length;
        int[] height=new int[cols];
         int maxArea=0;

         for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(matrix[i][j]=='1'){
                    height[j]+=1;
                }
                else{
                    height[j]=0;
                }
            }
            maxArea=Math.max(maxArea,largestRectangle(height));
         }
         return maxArea;
    }
    private static int largestRectangle(int[] height){
        int n=height.length;
         int maxArea=0;
         Stack<Integer>s=new Stack<>();

         for(int i=0;i<=n;i++){
            int h=i==n?0:height[i];
            while(!s.isEmpty()&& h<height[s.peek()]){
                int heights=height[s.pop()];
                int width=s.isEmpty()?i:i-s.peek()-1;
                int area=heights*width;
                maxArea=Math.max(maxArea,area);
            }
            s.push(i);
         }
         return maxArea;
    }
}