// class Solution {

//     static boolean solve(int[] nums, int index) {

//         // Reached the last index
//         if (index >= nums.length - 1) {
//             return true;
//         }

//         // Cannot move further
//         if (nums[index] == 0) {
//             return false;
//         }

//         int jumpValue = nums[index];

//         // Try every possible jump
//         for (int jump = 1; jump <= jumpValue; jump++) {
//             if (solve(nums, index + jump)) {
//                 return true;
//             }
//         }

//         return false;
//     }

//     public boolean canJump(int[] nums) {
//         return solve(nums, 0);
//     }
// }
class Solution{
    public boolean canJump(int[]nums){
int maxReach=0;
for(int i=0;i<nums.length;i++){
if(i>maxReach) 
return false;
maxReach=Math.max(maxReach,i+nums[i]);
}
return true;
}
}
