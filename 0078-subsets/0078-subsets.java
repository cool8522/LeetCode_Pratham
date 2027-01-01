class Solution {
    private void fuct(int[] nums,int index,List<Integer> temp, List<List<Integer>> ans){
        if(index == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        fuct(nums,index+1,temp,ans);

        temp.remove(temp.size()-1);
        fuct(nums,index+1,temp,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        fuct(nums,0,new ArrayList<>(), ans);

        return ans;
        
    }
}