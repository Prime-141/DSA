class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n = nums.length;
        for(int i=1; i<n; i++)
        {
            nums[i] = nums[i]+nums[i-1];
        }
        int max=0,min=0;
        for(int i=0; i<n; i++)
        {
            max = Math.max(max,nums[i]);
            min = Math.min(min,nums[i]);
        }
        return max-min;
    }
}