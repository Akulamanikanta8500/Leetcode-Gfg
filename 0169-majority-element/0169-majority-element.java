class Solution {
    public int majorityElement(int[] nums) {
        
        Map<Integer,Integer> h=new HashMap<>();
        for(int key:nums){
            h.put(key,h.getOrDefault(key,0)+1);
        }
        int max=0;
        int res=0;
        for(int key:h.keySet()){
            int value=h.get(key);
            if(value>max){
                max=value;
                res=key;
            }
        }
        return res;
    }
}