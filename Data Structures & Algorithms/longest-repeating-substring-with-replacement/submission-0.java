class Solution {
    public int characterReplacement(String s, int k) {
        
        char [] chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        int maxLength = 0;

        for (char capital : chars) {

            int rear = 0;
            int swapped = 0;

            for (int front = 0; front < s.length(); front++) {
                
                if (s.charAt(front) != capital) {
                    swapped++;
                }
                while (swapped > k) {
                    
                    if (s.charAt(rear) != capital) {
                        swapped--;
                    }
                    
                    rear++;
                }

                maxLength = Math.max(maxLength, front - rear + 1);
            }
        }

        return maxLength;
    }
}
