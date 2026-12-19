class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        int count = 0;

        for (int num : nums) {
            if (seen.contains(num)) {
                count++;
            } else {
                seen.add(num);
            }
        }

        return count;
    }
}