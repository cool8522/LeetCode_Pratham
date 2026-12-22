class Solution {
    private int first(int[] nums, int low, int high, int target) {
        if (low > high) {
            return low;
        }

        int mid = low + (high - low) / 2;

        if (nums[mid] >= target) {
            return first(nums, low, mid - 1, target);
        }
        else {
            return first(nums, mid + 1, high, target);
        }
    }

    private int last(int[] nums, int low, int high, int target) {
        if (low > high) {
            return high;
        }

        int mid = low + (high - low) / 2;

        if (nums[mid] <= target) {
            return last(nums, mid + 1, high, target);
        }
        else {
            return last(nums, low, mid - 1, target);
        }
    }
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;

        int f = first(nums, 0, n - 1, target);

        if (f == n || nums[f] != target) {
            return new int[]{-1, -1};
        }

        int l = last(nums, 0, n - 1, target);

        return new int[]{f, l};
    }
}