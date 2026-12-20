class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    // Sum of all subarray maximums
    private long sumMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {

            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] <= nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty()
                        ? mid + 1
                        : mid - st.peek();

                int right = i - mid;

                sum += (long) nums[mid] * left * right;
            }

            st.push(i);
        }

        return sum;
    }

    // Sum of all subarray minimums
    private long sumMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {

            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] >= nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty()
                        ? mid + 1
                        : mid - st.peek();

                int right = i - mid;

                sum += (long) nums[mid] * left * right;
            }

            st.push(i);
        }

        return sum;
    }
}
