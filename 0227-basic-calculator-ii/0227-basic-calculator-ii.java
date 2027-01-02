class Solution {
    public int calculate(String s) {
        int n=s.length();
        List<Integer>nums=new ArrayList<>();
        List<Character>op=new ArrayList<>();
        int num=0;
        for(char ch:s.toCharArray()){
            if(ch==' ') continue;

            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }
            else{
                nums.add(num);
                op.add(ch);
                num=0;
            }
        }
        nums.add(num);

    
        for(int i=0;i<op.size();){
            if(op.get(i)=='*'||op.get(i)=='/'){
               int a=nums.get(i);
               int b=nums.get(i+1);
               int result=(op.get(i)=='*')?a*b:a/b;
               
               nums.set(i,result);
               nums.remove(i+1);
               op.remove(i);
            }else{
                i++;
            }
        }
        int result=nums.get(0);
        for(int i=0;i<op.size();i++){
          if (op.get(i)=='+') result+=nums.get(i+1);
          else  result-=nums.get(i+1);
        }
        return result;
    }
}