class Solution {
    public int findNonMinOrMax(int[] nums) {
        int n=nums.length;
        if(n==2) return -1;

        int min_value=Integer.MAX_VALUE;
        int max_value=Integer.MIN_VALUE;

        for(int idx=0;idx<n;idx++){
            min_value=Math.min(min_value,nums[idx]);
            max_value=Math.max(max_value,nums[idx]);
        }

        for(int idx=0;idx<n;idx++){
            if(nums[idx]!=min_value && nums[idx]!=max_value) return nums[idx];
        }

        return -1;
    }
}