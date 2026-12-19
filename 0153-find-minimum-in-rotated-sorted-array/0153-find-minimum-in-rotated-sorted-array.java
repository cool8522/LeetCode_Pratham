class Solution {
    private int fuct(int[] nums, int low, int high) {

        if (low == high) {
            return nums[low];
        }

        int mid = low + (high - low) / 2;

        if (nums[mid] > nums[high]) {
            return fuct(nums, mid + 1, high);
        }
        else {
            return fuct(nums, low, mid);
        }
    }

    public int findMin(int[] nums) {
        return fuct(nums, 0, nums.length - 1);
    }
}