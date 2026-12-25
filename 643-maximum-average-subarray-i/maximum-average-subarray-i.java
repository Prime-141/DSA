class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum= 0;
        
        for(int i=0; i<k; i++)
        {
            sum += nums[i];
        }
        int maxSum = sum;

        for(int i=k; i<n; i++)
        {
            int left = nums[i-k];
            int right = nums[i];
            sum = (sum - left) + right;
            maxSum = Math.max(maxSum,sum);
        }

         return (double) maxSum/k;
        
    }
}