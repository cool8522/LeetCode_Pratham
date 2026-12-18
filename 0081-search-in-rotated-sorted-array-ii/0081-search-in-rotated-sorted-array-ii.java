class Solution {
    private boolean fuct(int[] nums, int low, int high, int target){
    if (low> high){
        return false;

    }
    int mid = low + (high-low)/2;
    if (nums[mid]==target){
        return true;
    }
    if(nums[low]==nums[mid] && nums[mid]==nums[high]){
        return fuct(nums,low+1,high-1,target);
    }
    if (nums[low]<=nums[mid]){
        if (nums[low]<=target && target<=nums[mid]){
            return fuct(nums,low,mid-1,target);
        }else{
            return fuct(nums,mid+1,high,target);
        }
    }else{
        if(nums[mid]<=target && target <= nums[high]){
            return fuct(nums,mid+1,high,target);
        }else{
            return fuct(nums,low,mid-1,target);
        }
    }
    }
    public boolean search(int[] nums, int target) {
        return fuct(nums, 0, nums.length - 1, target);
    }
}