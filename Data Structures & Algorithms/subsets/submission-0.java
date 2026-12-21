class Solution {
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        getAllSubSets(0, nums, temp);

        return list;
    }
    public void getAllSubSets(int i , int[] nums, List<Integer> temp){
        if(i >= nums.length){
            list.add(new ArrayList<>(temp));
            return;
        }

      temp.add(nums[i]);
       getAllSubSets(i+1, nums, temp);

        if(temp.size() > 0){
            temp.remove(temp.size()-1);
        }

       getAllSubSets(i+1, nums, temp);
    }
}
