import java.util.*;
class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int n = nums.length;

        int c=0;
       /* for(int i=0; i<n; i++)
        {
            for(int j=i+1; j<n; j++)
            {
                if(nums[j] - nums[i] == diff)
                {
                    for(int k=j+1; k<n; k++)
                {
                    if(nums[k] - nums[j]==diff)
                    {
                        c++;
                    }
                }
                }
                
            }
        }
        return c;

         */

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums)
        {
            set.add(num);
        }

        for(int num : nums)
        {
            if(set.contains(num+diff) && set.contains(num+2*diff))
            {
                c++;
            }
        }
        return c;
    }
}