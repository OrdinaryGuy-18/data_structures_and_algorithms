class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int leftCount = 0, pivotCount = 0;
        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == pivot)
                pivotCount++;
            else if (nums[i] < pivot)
                leftCount++;
        }

        int leftIdx = 0, pivotIdx = leftCount, rightIdx = leftCount + pivotCount;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == pivot)
                result[pivotIdx++] = nums[i];
            else if (nums[i] < pivot)
                result[leftIdx++] = nums[i];
            else
                result[rightIdx++] = nums[i];
        }

        return result;
    }
}