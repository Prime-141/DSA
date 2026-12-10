import java.util.*;
class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int n=nums.length;
        int c=0;
        int l=0;
        int sum=0;
        map.put(0,-1);
        for(int i=0; i<n; i++)
        {
            sum+= nums[i];
            
            int r = sum%k;
            if(map.containsKey(r))
            {
                if(i-map.get(r)>=2)
                {
                    return true;
                }
                
            }
            else
            {
                    map.put(r,i);
            }
        }
        
        return false;
    }
}