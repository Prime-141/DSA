class Solution {
    public int removeElement(int[] nums, int val) {
      /*  int size = nums.length;

        for (int i = 0; i < size; i++) {
            if (nums[i] == val) {
                for (int k = i; k < size - 1; k++) {
                    nums[k] = nums[k + 1];
                }
                size--;
                i--; // because we shifted elements
            }
        }

        return size; // LeetCode expects new length */

        int n = nums.length;
        int c=0;
        for(int i=0; i<n; i++)
        {
            if(nums[i] != val)
            {
                nums[c] = nums[i];
                c++;
            }
        }
        return c;
    }
}
