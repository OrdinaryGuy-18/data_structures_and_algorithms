class Solution {
    public int dominantIndex(int[] nums) {
        int largest=Integer.MIN_VALUE;
        int largest_idx=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>largest){
                largest_idx=i;
                largest=nums[i];
            }
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]==largest) continue;
            if(nums[i]*2>largest) return -1;
        }

        return largest_idx;
    }
}