class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int l = 0, r = n - 1;

        while (l < r) {
            int m = l + (r - l) / 2;

            //nums[m] > nums[r]: The element at m is greater than the rightmost element of the current range, which means the rotation drop (inflection point) must lie strictly to the right of m. So l = m + 1 is safe. because what is the whole array is completely sorted and not roatated any time, so nums[0] will be answer, so dont use if(nums[l]<nums[mid]){l=mid+1;} as it will skip nums[0];

            if (nums[m] < nums[r]) {
                r = m;
            } else {
                l = m + 1;
            }
        }
        return nums[l];
    }
}