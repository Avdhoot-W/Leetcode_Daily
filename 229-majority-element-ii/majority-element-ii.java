class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }else{
                map.put(nums[i],1);
            }
        }
        for(int i : nums){
            if(map.get(i) > nums.length/3 && !list.contains(i)){
                list.add(i);
            }
        }
        return list;
    }
}