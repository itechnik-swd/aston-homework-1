package ru.astondevs;

import java.util.Objects;

public class OwnHashMapImplementation<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final double DEFAULT_LOAD_FACTOR = 0.75;

    private final double loadFactor;
    private Entry<K, V>[] table;
    private int capacity;
    private int size;

    static class Entry<K, V> {
        final int hash;
        final K key;
        V value;
        Entry<K, V> next;

        Entry(int hash, K key, V value, Entry<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public OwnHashMapImplementation() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public OwnHashMapImplementation(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    public OwnHashMapImplementation(int initialCapacity, double loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        }

        if (loadFactor <= 0 || Double.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal load factor: " + loadFactor);
        }

        this.loadFactor = loadFactor;
        this.table = new Entry[initialCapacity];
        this.capacity = (int)(initialCapacity * loadFactor);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;

        for (Entry<K, V> entry : table) {
            for (Entry<K, V> e = entry; e != null; e = e.next) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(e.key).append("=").append(e.value);
                first = false;
            }
        }

        sb.append("}");
        return sb.toString();
    }

    private int hash(Object key) {
        if (key == null) {
            return 0;
        }

        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    private int indexFor(int hash) {
        return hash & (capacity - 1);
    }

    public V put(K key, V value) {
        int hash = hash(key);
        int i = indexFor(hash);
        Entry<K, V> head = table[i];

        if (head == null) {
            table[i] = new Entry<>(hash, key, value, null);
            size++;
            if (size >= capacity * loadFactor) {
                resize();
            }
            return null;
        }

        for (Entry<K, V> e = head; e != null; e = e.next) {
            if (e.hash == hash && Objects.equals(e.key, key)) {
                V oldValue = e.value;
                e.value = value;
                return oldValue;
            }
        }

        table[i] = new Entry<>(hash, key, value, head);
        size++;
        if (size >= capacity * loadFactor) {
            resize();
        }
        return null;
    }

    public V get(Object key) {
        int hash = hash(key);
        int i = indexFor(hash);
        Entry<K, V> head = table[i];

        if (head == null) {
            return null;
        }

        for (Entry<K, V> e = head; e != null; e = e.next) {
            if (e.hash == hash && Objects.equals(e.key, key)) {
                return e.value;
            }
        }

        return null;
    }

    public V remove(Object key) {
        int hash = hash(key);
        int i = indexFor(hash);
        Entry<K, V> head = table[i];

        if (head == null) {
            return null;
        }

        if (Objects.equals(head.key, key)) {
            table[i] = head.next;
            size--;
            return head.value;
        }

        for (Entry<K, V> e = head; e.next != null; e = e.next) {
            Entry<K, V> next = e.next;
            if (next.hash == hash && Objects.equals(next.key, key)) {
                e.next = next.next;
                size--;
                return next.value;
            }
        }

        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] oldTable = table;
        capacity <<= 1;
        Entry<K, V>[] newTable = new Entry[capacity];

        for (Entry<K, V> head : oldTable) {
            if (head == null) continue;

            Entry<K, V> e = head;
            while (e != null) {
                Entry<K, V> next = e.next;
                int i = indexFor(e.hash);
                e.next = newTable[i];
                newTable[i] = e;
                e = next;
            }
        }

        table = newTable;
    }

    public int size() {
        return size;
    }
}
