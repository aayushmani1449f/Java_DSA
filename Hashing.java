import java.util.LinkedList;

// A Custom Hash Map Implementation using separate chaining for collision resolution
class HashMapCustom<K, V> {
    private class Entry {
        K key;
        V value;
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] buckets;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public HashMapCustom(int capacity) {
        this.capacity = capacity;
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // Basic Hash Function
    private int getHash(K key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode() % capacity);
    }

    public void put(K key, V value) {
        int bucketIndex = getHash(key);
        LinkedList<Entry> bucket = buckets[bucketIndex];

        // Check if key already exists, update value
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        // Add new entry
        bucket.add(new Entry(key, value));
        size++;
    }

    public V get(K key) {
        int bucketIndex = getHash(key);
        LinkedList<Entry> bucket = buckets[bucketIndex];

        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public void remove(K key) {
        int bucketIndex = getHash(key);
        LinkedList<Entry> bucket = buckets[bucketIndex];

        Entry toRemove = null;
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            bucket.remove(toRemove);
            size--;
        }
    }
    
    public void display() {
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Entry entry : buckets[i]) {
                System.out.print("[" + entry.key + "=" + entry.value + "] -> ");
            }
            System.out.println("null");
        }
    }
}

public class Hashing {
    public static void main(String[] args) {
        System.out.println("--- Custom Hash Map Implementation ---");
        HashMapCustom<String, Integer> map = new HashMapCustom<>(5);
        
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        map.put("Eleven", 11); // May cause a collision depending on hash
        
        map.display();
        
        System.out.println("\nValue for 'Two': " + map.get("Two"));
        System.out.println("Removing 'Two'...");
        map.remove("Two");
        
        map.display();
    }
}
