
class Solution {
    public int largestRectangleArea(int[] heights) {

        int maxArea = 0;

        int ps[] = prevSmaller(heights);
        int ns[] = nextSmaller(heights);

        for (int i = 0; i < heights.length; i++) {

            int width = ns[i] - ps[i] - 1;

            int curr = width * heights[i];

            maxArea = Math.max(maxArea, curr);
        }

        return maxArea;
    }

    
    int[] prevSmaller(int a[]) {

        int n = a.length;
        int ps[] = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   a[st.peek()] >= a[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ps[i] = -1;
            } else {
                ps[i] = st.peek();
            }

            st.push(i);
        }

        return ps;
    }

    // Next Smaller Element
    int[] nextSmaller(int a[]) {

        int n = a.length;
        int ns[] = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() &&
                   a[st.peek()] >= a[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ns[i] = n;
            } else {
                ns[i] = st.peek();
            }

            st.push(i);
        }

        return ns;
    }
}
