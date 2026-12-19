class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0.0;
        for (int i = 0; i < n; ++i) {
            int maxi = 0, mini = 100;
            for (int j = i; j < n; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);
                ans += (double) maxi / mini;
            }
        }
        return ans;
    }
}