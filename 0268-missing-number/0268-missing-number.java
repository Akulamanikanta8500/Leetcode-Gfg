class Solution {
    public int missingNumber(int[] nums) {
        // int xor=nums.length;
        // for(int i=0;i<nums.length;i++){
        //     xor=xor^i^nums[i];

        // }
        int n=nums.length;
        int c=n*(n+1)/2;
        int a=0;
        for(int x:nums){
            a+=x;
        }
        
        return c-a;
    }
}