
class TimeValue {
    int timestamp;
    String value;

    TimeValue(int timestamp, String value) {
        this.timestamp = timestamp;
        this.value = value;
    }
}

class TimeMap {

    Map<String, List<TimeValue>> map = new HashMap<>();

    public TimeMap() {
    }

    public void set(String key, String value, int timestamp) {

        map.putIfAbsent(key, new ArrayList<>());

        map.get(key).add(new TimeValue(timestamp, value));
    }

    public String get(String key, int timestamp) {

        // Get the list for this key
        List<TimeValue> list = map.get(key);

        // Key doesn't exist
        if (list == null) {
            return "";
        }

        int left = 0;
        int right = list.size() - 1;
        int answer = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (list.get(mid).timestamp <= timestamp) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (answer == -1) {
            return "";
        }

        return list.get(answer).value;
    }
}
