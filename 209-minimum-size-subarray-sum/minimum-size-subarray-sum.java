class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;

        int sum=0;
        int i=0,j=0;
        int minL = n+1;

        while(j<n)
        {
            sum += nums[j];
            
                // chota karna chah rahe window ko
            while(sum>=target)
            {
                minL = Math.min(minL,(j-i)+1);
                sum = sum - nums[i];
                i++;
            }
            
            j++;
        }
        if(minL == n+1)
        {
            return 0;
        }
        return minL;
    }
}