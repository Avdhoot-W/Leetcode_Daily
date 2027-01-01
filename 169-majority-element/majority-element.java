class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int cnt = nums.length / 2;
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
            
        }
        for(int i = 0; i < nums.length; i++){
            if(map.get(nums[i]) > cnt){
                System.out.println(map.get(nums[i]));
                return nums[i];
            }
        }

        return cnt;
        
    }
}