class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int l = 0, r = n - 1;
        int res = nums[0];
        while (l <= r) {
            if (nums[l] <= nums[r]) {
                res = nums[l];
                break;
            }
            int mid = l + (r - l) / 2;
            if (nums[l] <= nums[mid]) {

                l = mid + 1;

            } else {
                r = mid;
            }
        }
        return res;
    }
}