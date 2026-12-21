import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      /*  Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        for(int i=0; i<n-2; i++)
        {
            if(i>0 && nums[i]==nums[i-1]) continue;
            int start = i+1;
            int end = n-1;
            while(start<end)
            {
                int sum = nums[i]+nums[start]+nums[end];
                if(sum==0)
                {
                   ans.add(Arrays.asList(nums[i],nums[start],nums[end])) ;
                    while(start<end && nums[start]==nums[start+1]) start++;
                    while(start<end && nums[end]==nums[end-1]) end--;
                   start++;
                   end--;
                }
                else if(sum<0)
                {
                    start++;
                }
                else{
                    end--;
                }
            }
           
        }
          return ans; */


          Arrays.sort(nums);

          List<List<Integer>> ans = new ArrayList<>();

          int n = nums.length;
          for(int i=0; i<n-2; i++)
          {
            if(i>0 && nums[i] == nums[i-1]) continue;
            int p = i+1;
            int q = n-1;

            while(p<q)
            {
                int sum = nums[i] + nums[p] + nums[q];

                if(sum==0)
                {
                    ans.add(Arrays.asList(nums[i],nums[p],nums[q]));
                    
                    p++;
                    q--;
                    while(p<q && nums[p] == nums[p-1]) p++;
                    while(p<q && nums[q] == nums[q+1]) q--;
                }
                else if(sum<0)
                {
                    p++;
                }
                else
                {
                    q--;
                }
                
            }
            
          }
          return ans;
    }
}
