class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seenCharacters = new HashSet<>();
        
        int rear = 0;
        int front = 0;

        int maxUnique = 0;

        while (front < s.length()) {
            
            while (!seenCharacters.isEmpty() && seenCharacters.contains(s.charAt(front))) {
                seenCharacters.remove(s.charAt(rear));
                rear++;
            }
            
            seenCharacters.add(s.charAt(front));
            front++;
            
            maxUnique = Math.max(maxUnique, front - rear);
        }

        return maxUnique;
    }
}
