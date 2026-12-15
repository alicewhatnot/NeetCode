class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seenCharacters = new HashSet<>();
        
        int rear = 0;

        int maxUnique = 0;

        for (int front = 0; front < s.length(); front++) {
            
            while (!seenCharacters.isEmpty() && seenCharacters.contains(s.charAt(front))) {
                seenCharacters.remove(s.charAt(rear));
                rear++;
            }
            
            seenCharacters.add(s.charAt(front));
            
            maxUnique = Math.max(maxUnique, front - rear + 1);
        }

        return maxUnique;
    }
}
