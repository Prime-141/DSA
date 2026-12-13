import java.util.*;
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
      /*  boolean[] arr = new boolean[n+1];

        for(int i=0; i<n; i++)
        {
            if(nums[i] >0 && nums[i]<=n)
            {
                arr[nums[i]] = true;
            }
        }

        for(int i=1; i<n+1; i++)
        {
            if(arr[i]==false)
            {
                return i;
            }
        }
        return n+1; */

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums)
        {
            if(num>0)
            {
                map.put(num,map.getOrDefault(num,0)+1);
            }
        }
        for(int i=1; i<=n; i++)
        {
            if(!map.containsKey(i))
            {
                return i;
            }
        }
        return n+1;

    }
}