class Solution {
    public long maxProduct(int[] nums) {
       long first=0;
       long second=0;
       
        for(int i=0;i<nums.length;i++){
            long val=Math.abs((long) nums[i]);
        if(val>first){
        second=first;
        first=val;
        }
        else if(val>second){
        second=val;
    }
}
 return (long)(first * second) * 100000;

    }
}