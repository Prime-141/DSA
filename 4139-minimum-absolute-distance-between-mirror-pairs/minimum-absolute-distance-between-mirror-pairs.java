
import java.util.*;

class Solution {

    public static int rev(int n) {
        int rev = 0;

        while(n != 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            n = n / 10;
        }

        return rev;
    }

    public int minMirrorPairDistance(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int min = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++) {

            

            if(map.containsKey(nums[i])) {
                int diff = i - map.get(nums[i]);
                min = Math.min(min, diff);
            }

            map.put(rev(nums[i]), i);
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}
