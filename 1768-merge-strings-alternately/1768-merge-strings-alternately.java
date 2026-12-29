class Solution {
    public String mergeAlternately(String word1, String word2) {
        int l1 = word1.length();
        int l2 = word2.length();

        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0, k = 0;
        int n = l1 + l2;
        boolean flag = true;
        while (i < l1 && j < l2) {
            if (flag) {
                sb.append(word1.charAt(i));
                flag = false;
                i++;
            } else {
                sb.append(word2.charAt(j));
                flag = true;
                j++;
            }
        }
        while (i < l1) {
            sb.append(word1.charAt(i));
            i++;
        }
        while (j < l2) {
            sb.append(word2.charAt(j));
            j++;
        }
        return sb.toString();
    }
}