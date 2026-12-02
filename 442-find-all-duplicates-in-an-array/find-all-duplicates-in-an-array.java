class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> li = new ArrayList<>();
        int n = nums.length;
        
        for(int i = 0; i < n; i++){
         
            int x = Math.abs(nums[i]);
            int index = x - 1;
            if(nums[index] < 0){
                li.add(x);
            }else
                nums[index] = -nums[index];
           
        }
          return li;
    }
}
        
