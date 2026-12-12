class Solution {
    public int maximumCount(int[] nums) {
        int pos = 0, neg = 0, zero = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0)
                break;
            else if (nums[i] == 0)
                zero++;
            else
                neg++;
        }

        pos = nums.length - neg - zero;
        return (pos > neg) ? pos : neg;
    }
}