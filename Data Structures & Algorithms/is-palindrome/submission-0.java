class Solution {
    public boolean isPalindrome(String s) {
        String alphanum = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int len = alphanum.length();

        for (int i = 0; i < len; i++) {
            if (!(alphanum.charAt(i) == alphanum.charAt(len - i - 1))) { 
                return false;
            }
        }
        
        return true;
    }
}
