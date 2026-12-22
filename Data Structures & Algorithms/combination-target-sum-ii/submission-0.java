class Solution {
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(candidates);
        generateSum(0, 0, temp, candidates, target);
        
        return list;
    }
    public void generateSum(int i, int sum, List<Integer> temp, int[] nums, int target){
        
        if(sum == target){
            list.add(new ArrayList<>(temp));
            return;
        }
        
        if(sum > target || i >= nums.length){
            return;
        }

        temp.add(nums[i]);
        generateSum(i+1, sum+nums[i], temp, nums, target);

        while(i < nums.length-1 && nums[i] == nums[i+1]){
            i++;
        }

        if(temp.size() > 0)temp.remove(temp.size()-1);
        
        generateSum(i+1, sum, temp, nums, target);
    }
}
