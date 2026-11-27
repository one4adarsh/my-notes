# _part_07_map

<!-- TOC -->
* [_part_07_map](#_part_07_map)
  * [NavigableMap Interface](#navigablemap-interface)
    * [Superinterfaces](#superinterfaces)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
      * [Subsetting](#subsetting)
      * [Closest Match (inclusive)](#closest-match-inclusive)
      * [Closest Match (exclusive)](#closest-match-exclusive)
      * [First/Last](#firstlast)
      * [Polling](#polling)
      * [Navigating](#navigating)
    * [NavigableMap implementation](#navigablemap-implementation)
      * [TreeMap Class](#treemap-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Constructors](#constructors)
<!-- TOC -->

## NavigableMap Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/NavigableMap.html

extra features over SortedMap

- navigation methods to find the closest matches for given search targets

`Interface NavigableMap<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

### Superinterfaces

- Map<K,V>, SortedMap<K,V>

### Subinterfaces

- ConcurrentNavigableMap<K,V>

### Implementing Classes

- ConcurrentSkipListMap, TreeMap

### Methods

It adds new operations -

Accessing to Specific Keys or Entries
- lowest or greatest key or entry from this map
    - `firstKey()`, `firstEntry()`, `lastEntry()`, and `lastKey()`
- lowest key or entry greater than the provided key
    - `ceilingKey(key)`, `ceilingEntry(key)`, `higherKey(key)`, `higherEntry(key)`
        - ceiling methods may return a key that is equal to the provided key
        - key returned by the higher methods is strictly greater
- greatest key or entry lesser than the provided key
    - `floorKey(key)`, `floorEntry(key)`, `lowerKey(key)`, `lowerEntry(key)`
        - floor methods may return a key that is equal to the provided key
        - key returned by the higher methods is strictly lower

Accessing your Map with Queue-Like Features
- returns and removes the lowest entry
    - `pollFirstEntry()`
- returns and removes the greatest entry
    - `pollLastEntry()`

Getting Submap Views
- sub-map where you can decide to include or not the boundaries
- `subMap(fromKey, fromInclusive, toKey, toInclusive)`
- same for the head map
    - `headMap(toKey, inclusive)`
- same for the tail map
    - `tailMap(fromKey, inclusive)`

#### Subsetting

- `SortedMap<K,V> headMap(K toKey)`
    - Returns a view of the portion of this map whose keys are strictly less than toKey.
- `NavigableMap<K,V> headMap(K toKey, boolean inclusive)`
    - Returns a view of the portion of this map whose keys are less than (or equal to, if inclusive is true) toKey.
- `SortedMap<K,V> tailMap(K fromKey)`
    - Returns a view of the portion of this map whose keys are greater than or equal to fromKey.
- `NavigableMap<K,V> tailMap(K fromKey, boolean inclusive)`
    - Returns a view of the portion of this map whose keys are greater than (or equal to, if inclusive is true) fromKey.
- `SortedMap<K,V> subMap(K fromKey, K toKey)`
    - Returns a view of the portion of this map whose keys range from fromKey, inclusive, to toKey, exclusive.
- `NavigableMap<K,V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive)`
    - Returns a view of the portion of this map whose keys range from fromKey to toKey.

#### Closest Match (inclusive)

- `Map.Entry<K,V> ceilingEntry(K key)`
    - Returns a key-value mapping associated with the least key greater than or equal to the given key, or null if there
      is no such key.
- `K ceilingKey(K key)`
    - Returns the least key greater than or equal to the given key, or null if there is no such key.
- `Map.Entry<K,V> floorEntry(K key)`
    - Returns a key-value mapping associated with the greatest key less than or equal to the given key, or null if there
      is no such key.
- `K floorKey(K key)`
    - Returns the greatest key less than or equal to the given key, or null if there is no such key.

#### Closest Match (exclusive)

- `Map.Entry<K,V> higherEntry(K key)`
    - Returns a key-value mapping associated with the least key strictly greater than the given key, or null if there is
      no such key.
- `K higherKey(K key)`
    - Returns the least key strictly greater than the given key, or null if there is no such key.
- `Map.Entry<K,V> lowerEntry(K key)`
    - Returns a key-value mapping associated with the greatest key strictly less than the given key, or null if there is
      no such key.
- `K lowerKey(K key)`
    - Returns the greatest key strictly less than the given key, or null if there is no such key.

#### First/Last

- `Map.Entry<K,V> firstEntry()`
    - Returns a key-value mapping associated with the least key in this map, or null if the map is empty.
- `Map.Entry<K,V> lastEntry()`
    - Returns a key-value mapping associated with the greatest key in this map, or null if the map is empty.

#### Polling

- `Map.Entry<K,V> pollFirstEntry()`
    - Removes and returns a key-value mapping associated with the least key in this map, or null if the map is empty.
- `Map.Entry<K,V> pollLastEntry()`
    - Removes and returns a key-value mapping associated with the greatest key in this map, or null if the map is empty.

#### Navigating

- `NavigableSet<K> navigableKeySet()`
    - Returns a NavigableSet view of the keys contained in this map.
- `NavigableSet<K> descendingKeySet()`
    - Returns a reverse order NavigableSet view of the keys contained in this map.
- `NavigableMap<K,V> descendingMap()`
    - Returns a reverse order view of the mappings contained in this map.

### NavigableMap implementation

The NavigableMap interface has 1 implementation.

1. TreeMap https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html
    - The TreeMap class is a red-black tree, a well-known data structure.

Choose depending upon specific needs

- TreeMap: Store key-value pairs, keys sorted by their natural order or by an order specified by a Comparator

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
