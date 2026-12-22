class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            mp.putIfAbsent(key,new ArrayList<>());
            mp.get(key).add(strs[i]);
            
        }
        List<List<String>> li=new ArrayList<>();
        for(String key:mp.keySet()){
            li.add(mp.get(key));
        }
        return li;
    }
}
