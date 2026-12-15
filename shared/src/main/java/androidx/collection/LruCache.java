package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** An access-ordered cache. Subclass callbacks run outside the cache lock. */
public class LruCache<K, V> {
    private final LinkedHashMap<K, V> map;
    private int size;
    private int maxSize;
    private int putCount;
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private int missCount;

    public LruCache(int maxSize) {
        if (maxSize <= 0) throw new IllegalArgumentException("maxSize <= 0");
        this.maxSize = maxSize;
        map = new LinkedHashMap<>(0, 0.75f, true);
    }

    public void resize(int maxSize) {
        if (maxSize <= 0) throw new IllegalArgumentException("maxSize <= 0");
        synchronized (this) {
            this.maxSize = maxSize;
        }
        trimToSize(maxSize);
    }

    public final V get(K key) {
        if (key == null) throw new NullPointerException("key == null");
        synchronized (this) {
            V cached = map.get(key);
            if (cached != null) {
                hitCount++;
                return cached;
            }
            missCount++;
        }

        V created = create(key);
        if (created == null) return null;
        V previous;
        synchronized (this) {
            createCount++;
            previous = map.put(key, created);
            if (previous == null) {
                size += safeSizeOf(key, created);
            } else {
                // A concurrent put completed while create was running.
                map.put(key, previous);
            }
        }
        if (previous != null) {
            entryRemoved(false, key, created, previous);
            return previous;
        }
        trimToSize(maxSize);
        return created;
    }

    public final V put(K key, V value) {
        if (key == null || value == null) throw new NullPointerException("key == null || value == null");
        V previous;
        synchronized (this) {
            putCount++;
            size += safeSizeOf(key, value);
            previous = map.put(key, value);
            if (previous != null) size -= safeSizeOf(key, previous);
        }
        if (previous != null) entryRemoved(false, key, previous, value);
        trimToSize(maxSize);
        return previous;
    }

    public final V remove(K key) {
        if (key == null) throw new NullPointerException("key == null");
        V previous;
        synchronized (this) {
            previous = map.remove(key);
            if (previous != null) size -= safeSizeOf(key, previous);
        }
        if (previous != null) entryRemoved(false, key, previous, null);
        return previous;
    }

    public void trimToSize(int limit) {
        while (true) {
            K key;
            V value;
            synchronized (this) {
                if (size < 0 || (map.isEmpty() && size != 0)) {
                    throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
                }
                if (size <= limit || map.isEmpty()) return;
                Map.Entry<K, V> oldest = map.entrySet().iterator().next();
                key = oldest.getKey();
                value = oldest.getValue();
                map.remove(key);
                size -= safeSizeOf(key, value);
                evictionCount++;
            }
            entryRemoved(true, key, value, null);
        }
    }

    private int safeSizeOf(K key, V value) {
        int weight = sizeOf(key, value);
        if (weight < 0) throw new IllegalStateException("Negative size: " + key + "=" + value);
        return weight;
    }

    public int sizeOf(K key, V value) { return 1; }
    public V create(K key) { return null; }
    public void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {}

    public final void evictAll() { trimToSize(-1); }
    public final synchronized int size() { return size; }
    public final synchronized int maxSize() { return maxSize; }
    public final synchronized int putCount() { return putCount; }
    public final synchronized int hitCount() { return hitCount; }
    public final synchronized int missCount() { return missCount; }
    public final synchronized int createCount() { return createCount; }
    public final synchronized int evictionCount() { return evictionCount; }
    public final synchronized Map<K, V> snapshot() { return new LinkedHashMap<>(map); }

    @Override
    public final synchronized String toString() {
        int requests = hitCount + missCount;
        int hitRate = requests == 0 ? 0 : hitCount * 100 / requests;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]",
                maxSize, hitCount, missCount, hitRate);
    }
}
