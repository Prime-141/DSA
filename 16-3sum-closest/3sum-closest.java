class Solution {
    public int threeSumClosest(int[] nums, int target) {
       /* int size = nums.length;
        int closet = nums[0]+nums[1]+nums[2];
        for(int i=0; i<size; i++){
            for(int j=i+1; j<size; j++){
                for(int k=j+1; k<size; k++){
                
                int sum = nums[i]+nums[j]+nums[k];
                    if(Math.abs(sum-target)<Math.abs(closet-target)){
                        closet = sum;
                    }
                }
            }
        }
        return closet; */


        int n = nums.length;

        Arrays.sort(nums);

        int closest = nums[0] + nums[1] + nums[2];

        for(int i=0; i<n-2; i++)
        {
            if(i>0 && nums[i] == nums[i-1]) continue;

            int start = i+1;
            int end = n-1;

            while(start<end)
            {
                int sum = nums[i] + nums[start] + nums[end];

                if(Math.abs((long)sum-target) < Math.abs((long)closest - target))
                {
                    closest = sum;
                    
                    
                    
                }
                if(sum<target)
                {
                    start++;
                }
                else if(sum>target)
                {
                    end--;
                }
                else
                {
                    return target;
                }
            }
        }
        return closest;
    }
}