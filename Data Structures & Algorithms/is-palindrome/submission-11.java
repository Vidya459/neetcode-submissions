class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        char[] charlist = s.toCharArray();
        while(left < right) {
            while (left < right && !Character.isLetterOrDigit(charlist[left])) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(charlist[right])) {
                right--;
            }
            if (Character.toLowerCase(charlist[left]) != Character.toLowerCase(charlist[right])) {
                return false;
            }
            left ++;
            right--;
        }
        return true;
    }
}
