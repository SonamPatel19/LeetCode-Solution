class Solution {
    public int[] asteroidCollision(int[] asteroids) {
         int n=asteroids.length;
         ArrayList<Integer>list=new ArrayList<>();
         for(int i:asteroids){
            list.add(i);
         }

         int i=0;

         while(i<list.size()-1){
             int a=list.get(i);
             int b=list.get(i+1);
             if(a>0 && b<0){
                if(Math.abs(a)>Math.abs(b)){
                    list.remove(i+1);
                }
                else if(Math.abs(b)>Math.abs(a)){
                     list.remove(i);
                     if(i>0){
                    i-=1;
                }
                }
                else{
                    list.remove(i+1);
                    list.remove(i);
                    if(i>0){
                    i-=1;
                }
                }
                
             }
             else{
                i++;
             }
         }
         int[] ans=new int[list.size()];
         for(int j=0;j<list.size();j++){
            ans[j]=list.get(j);
         }
         return ans;
    }
}