class Solution {
    private int fuct(int[] nums, int low, int high){
        if(low==high){
            return nums[low];
        }
        int mid = low +(high - low)/2;
        if(mid%2 != 0){
            mid--;
        }
        if(nums[mid]==nums[mid+1]){
            return fuct(nums,mid+2,high);
        }else{
            return fuct(nums,low,mid);
        }
    }
    public int singleNonDuplicate(int[] nums) {
        return fuct(nums,0,nums.length-1);
    }
}