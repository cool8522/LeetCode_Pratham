class Solution {
    private int fuct(int[] nums,int low,int high, int target){
        if (low > high) {
            return -1;
        }
        int mid = low +(high-low)/2;
        if(nums[mid]==target){
            return mid;
        }
        if(nums[low]<=nums[mid]){
            if(nums[low]<=target && target<=nums[mid]){
                return fuct(nums,low,mid-1,target);
            }else{
                return fuct(nums,mid+1,high,target);
            }
        }else{
            if(nums[mid]<=target && target<=nums[high]){
                return fuct(nums,mid+1,high,target);
            }else{
                return fuct(nums,low,mid-1,target);
            }
        }
    }
    public int search(int[] nums, int target) {
        return fuct(nums, 0, nums.length - 1, target);
        
    }
}