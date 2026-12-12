class Solution {
    public int findClosestNumber(int[] nums) {
        int min_dist=Integer.MAX_VALUE;
        int max_value=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            int curr_dist=Math.abs(nums[i]);
            if(curr_dist<min_dist){
                min_dist=curr_dist;
                max_value=nums[i];
            }
            else if(curr_dist==min_dist){
                max_value=Math.max(max_value,nums[i]);
            }
            
        }

        return max_value;
    }
}