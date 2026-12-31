class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) { 
            while (i<s.length()-1 && !isAlphanumeric(s.charAt(i))) {
                i++;
            }
            while (j>=0 && !isAlphanumeric(s.charAt(j))) {
                j--;
            }
            while (i < j && isAlphanumeric(s.charAt(i)) && isAlphanumeric(s.charAt(j))) {
                if (Character.toLowerCase(s.charAt(i)) == Character.toLowerCase(s.charAt(j))) {
                    i++;
                    j--;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean isAlphanumeric(char ch) {
        return  (ch >= 'a' && ch <= 'z') || 
                (ch >= 'A' && ch <= 'Z') ||
                (ch >= '0' && ch <= '9');
    }
}
