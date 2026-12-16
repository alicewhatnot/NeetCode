class Solution {
    public boolean checkInclusion(String s1, String s2) {

        Map<Character, Integer> s1map = new HashMap<>();
        for (char s1char : s1.toCharArray()) {
            s1map.merge(s1char, 1, Integer::sum);
        }
        Map<Character, Integer> s2map = new HashMap<>();

        int matches = 0;

        for (int i = 0; i < s2.length(); i++) {
            char in = s2.charAt(i);
            s2map.merge(in, 1, Integer::sum);
            if (s1map.containsKey(in)) {
                if (s2map.get(in).equals(s1map.get(in))) { matches++; }
                else if (s2map.get(in) == s1map.get(in) + 1) { matches--; }
            }

            if (i >= s1.length()) {
                char out = s2.charAt(i - s1.length());
                if (s1map.containsKey(out)) {
                    if (s2map.get(out).equals(s1map.get(out))) { matches--; }
                    else if (s2map.get(out) == s1map.get(out) + 1) { matches++; }
                }
                s2map.merge(out, -1, Integer::sum);
            }

            if (matches == s1map.size()) return true;
        }

        return false;
    }
}
