class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer>mp=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        mp.put(nums[i],i);
       }
            for(int op[]:operations){
                int a=op[0];
                int b=op[1];
                int index=mp.get(a);
                nums[index]=b;
                mp.remove(a);
                mp.put(b,index);
            }
       return nums;
    }
}