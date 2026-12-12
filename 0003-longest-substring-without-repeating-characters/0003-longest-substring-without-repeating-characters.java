class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int max=0;
        int left=0;
        HashMap<Character,Integer>map=new HashMap<>();

        for(int right=0;right<n;right++){

            char ch=s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);
                while(map.get(ch)>1){
                    char cleft=s.charAt(left);
                    map.put(cleft,map.get(cleft)-1);
                    left++;
                }
            max=Math.max(max,right-left+1);

        }
        return max;
    }
}