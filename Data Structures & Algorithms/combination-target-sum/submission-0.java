class Solution {
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> temp = new ArrayList<>();
        checkSum(0, 0, nums, target, temp);

        return list;
    }
    public void checkSum(int i, int sum, int[] nums, int target, List<Integer> temp){
        
        if(sum == target){
            list.add(new ArrayList<>(temp));
            return;
        }
        
        if(sum > target || i >= nums.length){
            return;
        }

        temp.add(nums[i]);
        checkSum(i, sum+nums[i], nums, target, temp);
        
        temp.remove(temp.size()-1);
        checkSum(i+1, sum, nums, target, temp);

    }
}
