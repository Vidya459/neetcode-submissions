class Solution {
    public boolean isPalindrome(String s) {
        char[] charList = s.toCharArray();

        StringBuilder sb = new StringBuilder();

for (char c : charList) {
    if (Character.isLetterOrDigit(c)) {
        sb.append(c);
    }
}
        char[] result = sb.toString().toCharArray(); 
        int length = result.length;

        for(int i = 0; i < length/2; i++) {
            if (Character.toLowerCase(result[i]) != Character.toLowerCase(result[length-1-i])){
                return false;
            }
        }
        return true;
    }
}
