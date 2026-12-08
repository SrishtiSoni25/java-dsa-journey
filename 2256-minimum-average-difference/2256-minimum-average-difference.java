
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        long leftSum = 0;
        long rightSum = 0;

        int minDiff = Integer.MAX_VALUE;
        int resultIndex = -1;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum = totalSum - leftSum;

            int leftCount = i + 1;
            int rightCount = n - leftCount;

            long leftAverage = leftSum / leftCount;
            long rightAverage = (rightCount == 0) ? 0 : rightSum / rightCount;

            int currentDifference = (int) Math.abs(leftAverage - rightAverage);

            // Move this condition inside the loop
            if (currentDifference < minDiff) {
                minDiff = currentDifference;
                resultIndex = i;
            }
        }

        return resultIndex;
    }
}
