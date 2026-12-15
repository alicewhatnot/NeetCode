class Solution {
    public int characterReplacement(String s, int k) {
        

        Map<Character, Integer> freqMap = new HashMap<>();

        int maxLength = 0;

        int maxFreq = 0;

        int rear = 0;

        for (int front = 0; front < s.length(); front++) {
            
            int capFreq = freqMap.containsKey(s.charAt(front)) ? freqMap.get(s.charAt(front)) + 1 : 1;
            freqMap.put(s.charAt(front), capFreq);
            
            if (capFreq > maxFreq) {
                maxFreq = freqMap.get(s.charAt(front));
            }
            
            while (front - rear + 1 - maxFreq > k) {
                freqMap.put(s.charAt(rear), freqMap.get(s.charAt(rear)) - 1);
                rear++; 
            }

            maxLength = Math.max(maxLength, front - rear + 1);
        }

        return maxLength;
    }
}
