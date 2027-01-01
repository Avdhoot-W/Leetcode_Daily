class Solution {
    public int majorityElement(int[] nums) {
        int count = nums.length / 2;
        for(int i : nums){
            int freq = 0;
            for(int j : nums){
                if(i == j){
                    freq++;
                }
            }
            if(freq > count){
                return i;
            }
        }

        return -1;
        
    }
}