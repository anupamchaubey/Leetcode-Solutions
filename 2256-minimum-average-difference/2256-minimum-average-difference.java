class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] left = new long[n];
        long[] right = new long[n];
        left[0] = nums[0];
        right[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            left[i] = nums[i] + left[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] + right[i + 1];
        }

        long minAvg = Integer.MAX_VALUE;
        int minIdx = -1;
        for (int i = 0; i < n; i++) {
            long l = left[i] / (i + 1);
            long r = 0;
            if (n - i - 1 == 0)
                r = 0;
            else
                r = right[i + 1] / (n - i - 1);
            long avg = Math.abs(l - r);
            if (avg < minAvg) {
                minAvg = avg;
                minIdx = i;
            }
        }
        return (int) minIdx;
    }
}