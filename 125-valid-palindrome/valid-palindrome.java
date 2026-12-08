class Solution {
    public boolean isPalindrome(String s) {
        // palindrome - a sequence of character that reads excat same from forward and backwords
        // for finding the charcter is aplha numeric or not we can use two methods
        //1. str.macthes("^[a-zA-Z0-9]+$") where ^ and $ ccheck complete string 
        //2. isLetterOrDeigit()
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left <right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            char leftchar = Character.toLowerCase(s.charAt(left));
            char rightchar = Character.toLowerCase(s.charAt(right));
            if(leftchar!=rightchar){
                return false;
            }
            left++;
            right--;

        }
        return true;
    }
}