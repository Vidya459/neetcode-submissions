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
        System.out.println(result);
        int length = result.length;
        int l = length/2;
        if (l == 0 && result.length == 2 && result[0] != result[1]) {
            return false;
        }
        for(int i = 0; i < l; i++) {
            if (Character.toLowerCase(result[i]) != Character.toLowerCase(result[length-1-i])){
                return false;
            }
        }
        return true;
    }
}
