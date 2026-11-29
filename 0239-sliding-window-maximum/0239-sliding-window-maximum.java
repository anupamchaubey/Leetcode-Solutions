class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int[] arr = new int[n - k + 1];
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && nums[i] >= nums[dq.peekLast()]) {
                dq.pollLast();
            }
            dq.addLast(i);
            if (i - dq.peekFirst() + 1 > k)
                dq.pollFirst();
            if (i >= k - 1) {
                arr[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return arr;
    }
}