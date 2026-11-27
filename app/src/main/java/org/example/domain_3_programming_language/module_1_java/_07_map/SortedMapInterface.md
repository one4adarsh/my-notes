# _part_07_map

<!-- TOC -->
* [_part_07_map](#_part_07_map)
  * [SortedMap Interface](#sortedmap-interface)
    * [Superinterfaces](#superinterfaces)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
    * [SortedMap implementation](#sortedmap-implementation)
      * [TreeMap Class](#treemap-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Constructors](#constructors)
<!-- TOC -->

## SortedMap Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/SortedMap.html

extra features over Map

- key/value pairs sorted by key

`Interface SortedMap<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

### Superinterfaces

- Map<K,V>

### Subinterfaces

- ConcurrentNavigableMap<K,V>, NavigableMap<K,V>

### Implementing Classes

- ConcurrentSkipListMap, TreeMap

### Methods

It adds new operations -

- get lowest and largest key
    - `firstKey()`, `lastKey()`
- SortedMap, whose keys are strictly less than toKey, or greater than or equal to fromKey
    - `headMap(toKey)`, `tailMap(fromKey)`
- SortedMap, whose keys are strictly lesser than toKey, or greater than or equal to fromKey.
    - `subMap(fromKey, toKey)`

### SortedMap implementation

The SortedMap interface has 1 implementation.

1. TreeMap https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html

Choose depending upon specific needs

- TreeMap: Store key/value pairs, keys sorted by their natural order or by an order specified by a Comparator

#### TreeMap Class

`Class TreeMap<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

##### Implemented Interfaces

- Serializable, Cloneable, Map<K,V>, NavigableMap<K,V>, SortedMap<K,V>

##### Constructors

- `TreeMap()`
    - Constructs a new, empty tree map, using the natural ordering of its keys.
- `TreeMap(Comparator<? super K> comparator)`
    - Constructs a new, empty tree map, ordered according to the given comparator.
- `TreeMap(Map<? extends K,? extends V> m)`
    - Constructs a new tree map containing the same mappings as the given map, ordered according to the natural ordering
      of its keys.
- `TreeMap(SortedMap<K,? extends V> m)`
    - Constructs a new tree map containing the same mappings and using the same ordering as the specified sorted map.
