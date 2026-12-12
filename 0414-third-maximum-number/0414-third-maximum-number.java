class Solution {
    public int thirdMax(int[] nums) {
        int n=nums.length;

        long first_max=Long.MIN_VALUE;
        long second_max=Long.MIN_VALUE;
        long third_max=Long.MIN_VALUE;

        for(int i=0;i<n;i++){
            if((long)nums[i]>first_max){
                third_max=second_max;
                second_max=first_max;
                first_max=(long)nums[i];
            }
            else if((long)nums[i]>second_max && (long)nums[i]<first_max){
                third_max=second_max;
                second_max=(long)nums[i];
            }
            else if((long)nums[i]>third_max && (long)nums[i]<second_max){
                third_max=(long)nums[i];
            }
        }
        System.out.println(first_max+" "+third_max+" ");
        return (int)((third_max != Long.MIN_VALUE) ? third_max : first_max);
    }
}