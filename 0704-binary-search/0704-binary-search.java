class Solution {
    private int fuct(int[] nums,int low,int high,int target){
        if(low>high){
            return -1;
        }
        
        
        int mid = low + (high-low)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(target>nums[mid]){
            return fuct(nums,mid+1,high, target);
        }
        else{
            return fuct(nums, low,mid-1, target);
        }
        
    }
    public int search(int[] nums, int target) {
        return fuct(nums,0,nums.length-1,target);
        // int low =0; 
        // int high = nums.length-1;
        // while(low<=high){
        //     int mid = (low + high)/2;
        //     if(nums[mid]==target){
        //         return mid;
        //     }
        //     else if(target>nums[mid]){
        //         low = mid+1;
        //     }else{
        //         high = mid-1;
        //     }

        // }
        // return -1;
    }
}