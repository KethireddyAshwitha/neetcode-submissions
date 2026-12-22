class Solution {

    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(nums);
        generateSum(0, temp, nums);
        
        return list;
    }
    public void generateSum(int i, List<Integer> temp, int[] nums){
        
       
        if(i >= nums.length){
            list.add(new ArrayList<>(temp));
            return;
        }

        
        temp.add(nums[i]);
        generateSum(i+1, temp, nums);

        while(i < nums.length-1 && nums[i] == nums[i+1]){
            i++;
        }
        if(temp.size() > 0)temp.remove(temp.size()-1);
        
        generateSum(i+1,  temp, nums);
    
    }
}
