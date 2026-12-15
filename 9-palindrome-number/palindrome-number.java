
class Solution {
    public boolean isPalindrome(int x) {
       if(x<0){
        return false;
       }
       int rev=0;
       int digit;
       int c;
       c=x;
       while(x>0){
        digit = x%10;
        rev = (rev*10)+digit;
        x=x/10;
       }
       if(c==rev){
        return true;
       }
       else{
        return false;
       }
    }

    public static void main(String[] args){
        Solution s1 = new Solution();
        s1.isPalindrome(141);
    }
}