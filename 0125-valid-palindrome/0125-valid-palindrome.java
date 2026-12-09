class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        boolean palindrome=true;
        s=s.toLowerCase();
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(s.charAt(left)!=s.charAt(right)){
                palindrome=false;
                return palindrome;
            }
            left++;
            right--;
        }
        return true;
    }
}