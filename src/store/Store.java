package store;

import java.util.HashMap;
import java.util.Map;

public class Store {
    private final Map<String, String> data = new HashMap<>();
    private final Map<String, Long> expiryMap = new HashMap<>();

    private void removeIfExpired(String key) {
        Long deadline = expiryMap.get(key);
        if (deadline != null && System.currentTimeMillis() >= deadline) {
            data.remove(key);
            expiryMap.remove(key);
        }
    }

    public synchronized void set(String key, String val) {
        data.put(key, val);
        expiryMap.remove(key);
    }

    public synchronized String get(String key) {
        removeIfExpired(key);
        return data.get(key);
    }

    public synchronized boolean del(String key) {
        removeIfExpired(key);
        expiryMap.remove(key);
        return data.remove(key) != null;
    }

    public synchronized boolean expire(String key, long seconds) {
        removeIfExpired(key);
        if (!data.containsKey(key)) return false;

        if (seconds <= 0) {
            data.remove(key);
            expiryMap.remove(key);
            return true;
        }

        long now = System.currentTimeMillis();
        long maxSeconds = (Long.MAX_VALUE - now) / 1000;
        long deadline = (seconds > maxSeconds) ? Long.MAX_VALUE : now + seconds * 1000;

        expiryMap.put(key, deadline);
        return true;
    }

    public synchronized long ttl(String key) {
        removeIfExpired(key);
        if (!data.containsKey(key)) return -2;
        Long deadline = expiryMap.get(key);
        if (deadline == null) return -1;
        long millisLeft = deadline - System.currentTimeMillis();
        if (millisLeft <= 0) {
            data.remove(key);
            expiryMap.remove(key);
            return -2;
        }
        return millisLeft > Long.MAX_VALUE - 999
        ? Long.MAX_VALUE / 1000
        : (millisLeft + 999) / 1000;
    }
}