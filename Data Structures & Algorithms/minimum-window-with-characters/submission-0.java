class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> tMap = new HashMap<>();
        for (char tChar : t.toCharArray()) {
            tMap.merge(tChar, 1, Integer::sum);
        }

        Map<Character, Integer> sMap = new HashMap<>();

        int matches = 0;
        int l = 0;
        int r = 0;
        
        int smallestL = 0;
        int smallestR = 0;

        int windowSize = Integer.MAX_VALUE;

        while (r < s.length()) {

            char in = s.charAt(r);
            sMap.merge(in, 1, Integer::sum);
            if (tMap.containsKey(in)) {
                if (sMap.get(in).equals(tMap.get(in))) { matches++; }
            }



            while (matches == tMap.size()) {
                if (r - l + 1 < windowSize) {
                    windowSize = r - l + 1;
                    smallestL = l;
                    smallestR = r;
                }
                char out = s.charAt(l);
                if (tMap.containsKey(out)) {
                    if (tMap.get(out).equals(sMap.get(out))) { matches--; }
                }
                sMap.merge(out, -1, Integer::sum);
                l++;
            }

            r++;
        }

        if (windowSize == Integer.MAX_VALUE) {
            return "";
        } else {
            return s.substring(smallestL, smallestR + 1);
        } 
    }
}
