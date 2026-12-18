import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class MyHashMap <K, V> {
    private static final int DEFAULT_CAPACITY = 8;

    private static final double DEFAULT_LOAD_FACTOR = 0.75;

    private static class Entry<K,V> {
        final K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private List<Entry<K,V>>[] buckets;

    private int size;

    private final double loadFactor;

    public MyHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public MyHashMap(double loadFactor) {
        this(DEFAULT_CAPACITY, loadFactor);
    }

    public MyHashMap(int initialCapacity, double loadFactor) {
        if (initialCapacity <= 0 || loadFactor <= 0) {
            throw new IllegalArgumentException("Начальная ёмкость и коэффициент загрузки должны быть больше нуля");
        }

        this.buckets = new ArrayList[initialCapacity];

        for (int i = 0; i < initialCapacity; i++){
            this.buckets[i] = new ArrayList<>();
        }

        this.loadFactor = loadFactor;
        this.size = 0;
    }

    private int getBucketIndex(K key) {
        if (key == null) {
            return 0;
        }
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    private void resize() {
        List<Entry<K,V>> [] oldBuckets = buckets;
        int newCapacity = oldBuckets.length * 2;
        buckets = new ArrayList[newCapacity];
        for (int i = 0; i < newCapacity; i++) {
            buckets[i] = new ArrayList<>();
        }
        size = 0;

        for (List<Entry<K,V>> oldBucket : oldBuckets) {
            for (Entry<K,V> entry : oldBucket) {
                put(entry.key, entry.value);
            }
        }
    }

    public V put(K key, V value) {
        if ((double) (size + 1) / buckets.length > loadFactor ) {
            resize();
        }

        int index = getBucketIndex(key);
        List<Entry<K,V>> bucket = buckets[index];

        for (Entry<K,V> entry : bucket) {
            if (Objects.equals(entry.key, key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }

        bucket.add(new Entry<>(key, value));
        size++;
        return null;
    }

    public V get (K key) {
        int index = getBucketIndex(key);
        List<Entry<K,V>> bucket = buckets[index];

        for (Entry<K,V> entry : bucket) {
            if (Objects.equals(entry.key, key)) {
                return entry.value;
            }
        }
        return null;
    }

    public V remove(K key) {
        int index = getBucketIndex(key);
        List<Entry<K,V>> bucket = buckets[index];

        Iterator<Entry<K,V>> iterator = bucket.iterator();
        while (iterator.hasNext()) {
            Entry<K,V> entry = iterator.next();
            if (Objects.equals(entry.key, key)) {
                V removedValue = entry.value;
                iterator.remove();
                size--;
                return removedValue;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }
}
