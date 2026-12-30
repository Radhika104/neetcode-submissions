


class TimestampMap {
    int timestamp;
    String value;

    TimestampMap(int timestamp, String value) {
        this.timestamp = timestamp;
        this.value = value;
    }
}

class TimeMap {

    private HashMap<String, List<TimestampMap>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        if (!map.containsKey(key)) {
            List<TimestampMap> list = new ArrayList<>();
            map.put(key, list);
        }

        List<TimestampMap> list = map.get(key);

        list.add(new TimestampMap(timestamp, value));
    }

    public String get(String key, int timestamp) {

        if (map.containsKey(key)) {
            return binarySearch(map.get(key), timestamp);
        }

        return "";
    }

    private String binarySearch(List<TimestampMap> list, int timestamp) {

        int start = 0;
        int end = list.size() - 1;
        int matchIndex = -1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            TimestampMap entry = list.get(mid);

            if (entry.timestamp <= timestamp) {
                matchIndex = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        if (matchIndex == -1) {
            return "";
        }

        return list.get(matchIndex).value;
    }
}
