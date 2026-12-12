class Solution {
    public List<Integer> findAnagrams(String s, String p) {
          int n=s.length();
          HashMap<Character,Integer>map=new HashMap<>();
          int count=p.length();
          ArrayList<Integer>ans=new ArrayList<>();

          for(int i=0;i<p.length();i++){
             map.put(p.charAt(i),map.getOrDefault(p.charAt(i),0)+1);
          }

          int left=0;
          
          for(int right=0;right<s.length();right++){
              char ch=s.charAt(right);

              int val=map.getOrDefault(ch,0);
              if(val>0) count--;
              map.put(ch,val-1);

              if(right-left+1>p.length()){
                 char leftchar=s.charAt(left);

                 int leftVal=map.getOrDefault(leftchar,0);
                 if(leftVal>=0)  count++;
                 map.put(leftchar,leftVal+1);

                 left++;
              }

              if(count==0){
                ans.add(left);
              }
          }
          return ans;
    }
}