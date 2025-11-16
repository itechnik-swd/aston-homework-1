package ru.astondevs;

public class Main {
    public static void main(String[] args) {
        OwnHashMapImplementation<String, Integer> map = new OwnHashMapImplementation<>();

        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        System.out.println("get('one'): " + map.get("one"));
        System.out.println("get('two'): " + map.get("two"));
        System.out.println("get('three'): " + map.get("three"));
        System.out.println("get('four'): " + map.get("four"));

        map.put("two", 22);

        System.out.println("get('two'): " + map.get("two"));
        System.out.println("remove('three'): " + map.remove("three"));
        System.out.println("get('three'): " + map.get("three"));
        System.out.println("size of map: " + map.size());
        System.out.println(map);
        System.out.println();

        OwnHashMapImplementation<String, Integer> mapWithInitialCapacity =
                new OwnHashMapImplementation<>(8);

        for (int i = 0; i < 18; i++) {
            mapWithInitialCapacity.put("key" + i, i);
        }

        System.out.println("size of map with initial capacity: " + mapWithInitialCapacity.size());
        System.out.println(mapWithInitialCapacity);
        System.out.println();

        OwnHashMapImplementation<String, Integer> mapWithInitialCapacityAndLoadFactor =
                new OwnHashMapImplementation<>(8, 0.5);

        for (int i = 0; i < 20; i++) {
            mapWithInitialCapacityAndLoadFactor.put("key" + i, i);
        }

        System.out.println("size of map with initial capacity and load factor: " + mapWithInitialCapacityAndLoadFactor.size());
        System.out.println(mapWithInitialCapacityAndLoadFactor);
    }
}