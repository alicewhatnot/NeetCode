class TimeMap {
    private record Entry(int timestamp, String value) {}

    private Map<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<Entry> list = map.getOrDefault(key, List.of());
        String res = "";

        int l = 0;
        int r = list.size() - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (list.get(mid).timestamp() > timestamp) {
                r = mid;
                r--;
            } else {
                l = mid + 1;
            }
        }

        if (r > -1) {
            res = list.get(r).value();
        }
        return res;
    }
}
