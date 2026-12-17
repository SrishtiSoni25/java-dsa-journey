class Solution {
    public int sumOfUnique(int[] nums) {
      int[]freq=new int[101];//frequency count
      for(int num:nums){
        freq[num]++;
      } 
      int sum=0;
      for(int i=1;i<=100;i++){
        if(freq[i]==1)//if 1 add to sum
        sum+=i;
      }
      return sum;
    }
}