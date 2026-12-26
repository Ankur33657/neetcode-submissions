class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>mp=new HashMap<>();
        int res=Integer.MIN_VALUE;
        int curr=0;
        int i=0,j=0;
        while(j<s.length()){
            char ch=s.charAt(j);
            if(mp.getOrDefault(ch,0)==0){
              curr++;
              mp.put(ch,mp.getOrDefault(ch,0) +1);
              j++;
            }else{
                res=Math.max(res,curr);
             while(s.charAt(i)!=ch){
                char ch1=s.charAt(i);
                mp.put(ch1,mp.getOrDefault(ch1,0)-1);
                curr--;
                i++;
             }
             mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)-1);
                curr--;
                i++;
            }
        }
         res=Math.max(res,curr);
         return res;
    }
}
