class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int sum =0;
        int c=0;
        for(int i=0; i<k; i++)
        {
            sum += arr[i];
            
        }
        if(sum >= threshold * k)
        {
             c++;
        }

        for(int i=k; i<n; i++)
        {
            int l = arr[i-k];
            int r = arr[i];
            sum = (sum + r)-l;
            if(sum >= threshold * k)
            {
                c++;
            }
            
        }
        return c;
        
    }
}