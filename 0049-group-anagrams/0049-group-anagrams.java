class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,ArrayList<String>> h=new HashMap<>();
        for(int i=0;i<=strs.length-1;i++){
            char[] chars=strs[i].toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);
           if (!h.containsKey(key)){
            h.put(key,new ArrayList<String>());
           }
           h.get(key).add(strs[i]);
        }

   
        return new ArrayList<>( h.values());
    }
}