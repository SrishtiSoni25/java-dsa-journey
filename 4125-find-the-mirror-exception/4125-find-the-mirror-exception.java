class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int rev = reverseDigits(num);

            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }

    private int reverseDigits(int n) {
        int rev = 0;

        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n = n / 10;
        }

        return rev;
    }
}