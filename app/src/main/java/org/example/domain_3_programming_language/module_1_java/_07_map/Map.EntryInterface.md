# _part_07_map

<!-- TOC -->
* [_part_07_map](#_part_07_map)
  * [Map.Entry Interface](#mapentry-interface)
    * [Implementing Classes](#implementing-classes)
    * [Enclosing Interface](#enclosing-interface)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
<!-- TOC -->

## Map.Entry Interface

`Interface Map.Entry<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

### Implementing Classes

- AbstractMap.SimpleEntry, AbstractMap.SimpleImmutableEntry

### Enclosing Interface

- Map<K,V>

### Methods - Static

- `static <K extends Comparable<? super K>, V> Comparator<Map.Entry<K,V>> comparingByKey()`
    - Returns a comparator that compares Map.Entry in natural order on key.
- `static <K, V> Comparator<Map.Entry<K,V>> comparingByKey(Comparator<? super K> cmp)`
    - Returns a comparator that compares Map.Entry by key using the given Comparator.
- `static <K, V extends Comparable<? super V>>Comparator<Map.Entry<K,V>> comparingByValue()`
    - Returns a comparator that compares Map.Entry in natural order on value.
- `static <K, V> Comparator<Map.Entry<K,V>> comparingByValue(Comparator<? super V> cmp)`
    - Returns a comparator that compares Map.Entry by value using the given Comparator.
- `static <K, V> Map.Entry<K,V> copyOf(Map.Entry<? extends K,? extends V> e)`
    - Returns a copy of the given Map.Entry.

### Methods - Instance

- `boolean equals(Object o)`
    - Compares the specified object with this entry for equality.
- `K getKey()`
    - Returns the key corresponding to this entry.
- `V getValue()`
    - Returns the value corresponding to this entry.
- `int hashCode()`
    - Returns the hash code value for this map entry.
- `V setValue(V value)`
    - Replaces the value corresponding to this entry with the specified value (optional operation).


