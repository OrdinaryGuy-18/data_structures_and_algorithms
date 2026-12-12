class Solution {
    public int maxProduct(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        int secondmaxValue = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= maxValue) {
                secondmaxValue = maxValue;
                maxValue = nums[i];
            }
            else if(nums[i]>secondmaxValue){
                secondmaxValue=nums[i];
            }
        }


        return (maxValue - 1) * (secondmaxValue-1);
    }
}