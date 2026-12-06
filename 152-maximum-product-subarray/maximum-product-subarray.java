class Solution {
    public int crossPro(int a[], int l,int mid, int r)
    {
        int pro1=1;
        int pro2=1;
        int leftMax=Integer.MIN_VALUE;
        int leftMin = Integer.MAX_VALUE;

        
        for(int i=mid; i>=l; i--)
        {
            pro1 *= a[i];
            leftMax = Math.max(pro1,leftMax);
            leftMin = Math.min(pro1,leftMin);
        }
        int rightMax =Integer.MIN_VALUE;
        int rightMin = Integer.MAX_VALUE;
        for(int i=mid+1; i<=r; i++)
        {
            pro2 *= a[i];
            rightMax = Math.max(pro2,rightMax);
            rightMin = Math.min(pro2,rightMin);
        }
        int p1 =leftMax*rightMax;
        int p2 = leftMax*rightMin;
        int p3 = leftMin*rightMax;
        int p4 = leftMin*rightMin;

        return Math.max(Math.max(p1,p2),Math.max(p3,p4));
    }
    public int proSub(int a[], int l, int r)
    {
        if(l==r)
          return a[l];
        int mid = (l+r)/2;

        int m1 = Math.max(proSub(a,l,mid),proSub(a,mid+1,r));
        return Math.max(m1,crossPro(a,l,mid,r));
    }
    public int maxProduct(int[] nums) {
      //  return proSub(nums,0,nums.length-1);
     /* int n = nums.length;
      int maxPro = nums[0];
      int minPro = nums[0];
      int ans = nums[0];
      for(int i=1; i<n; i++)
      {
        if(nums[i] <0)
        {
            int temp = maxPro;
            maxPro = minPro;
            minPro = temp;
        }
        maxPro = Math.max(nums[i],nums[i]*maxPro);
        minPro = Math.min(nums[i],nums[i]*minPro);
        ans = Math.max(ans,maxPro);
      }
      return ans; */


      int n = nums.length;
      int maxEnd = nums[0];
      int minEnd = nums[0];

      int res = nums[0];

      for(int i=1; i<n; i++)
      {
        int v1 = nums[i];
        int v2 = nums[i]*maxEnd;
        int v3 = nums[i]*minEnd;
        maxEnd = Math.max(v1,Math.max(v2,v3));
        minEnd = Math.min(v1,Math.min(v2,v3));
        res = Math.max(res,Math.max(maxEnd,minEnd));
      }
      return res;
    }
}