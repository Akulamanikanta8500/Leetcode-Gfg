class Solution {
    public int getLeastFrequentDigit(int n) {
      HashMap<Integer,Integer>h=new HashMap<>();
      while(n!=0){
        int r=n%10;
        h.put(r,h.getOrDefault(r,0)+1);
        n=n/10;
      }  
      int digit=0;
      int res=Integer.MAX_VALUE;
      for(Integer key:h.keySet() ){
        int value=h.get(key);
        if(key<digit && value==res){
            res=value;
            digit=key;
        }else if(value<res){
            res=value;
            digit=key;

        }
      }
      return digit;
    }
}