# _part_07_map

<!-- TOC -->
* [_part_07_map](#_part_07_map)
  * [Map Interface](#map-interface)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
      * [Size & State](#size--state)
      * [Adding / Putting](#adding--putting)
      * [Getting](#getting)
      * [Removing](#removing)
      * [Replacing](#replacing)
      * [Computing / Merging](#computing--merging)
      * [Querying](#querying)
      * [Views / Iterating](#views--iterating)
      * [Object Methods](#object-methods)
    * [Map implementation](#map-implementation)
      * [HashMap Class](#hashmap-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Subclasses](#subclasses)
        * [Constructors](#constructors)
      * [LinkedHashMap Class](#linkedhashmap-class)
        * [Implemented Interfaces](#implemented-interfaces-1)
        * [Constructors](#constructors-1)
<!-- TOC -->

## Map Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Map.html

Map is a structure able to store key-value pairs

- value is any object your application needs to handle
- key is something that can represent this object
- relationship between a key and its bound value follows these two simple rules
    - a key can be bound to only one value
    - a value can be bound to several keys
- consequences for the content of the map due to above 2 rules
    - set of all the keys cannot have any duplicates, so it has the structure of a Set
    - set of all the key/value pairs cannot have duplicates either, so it also has the structure of a Set
    - set of all the values may have duplicates, so it has the structure of a plain Collection

`Interface Map<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

### Subinterfaces

- Bindings, ConcurrentMap<K,V>, ConcurrentNavigableMap<K,V>, NavigableMap<K,V>, SortedMap<K,V>

### Implementing Classes

- AbstractMap, Attributes, AuthProvider, ConcurrentHashMap, ConcurrentSkipListMap, EnumMap, HashMap, Hashtable, Headers,
  IdentityHashMap, LinkedHashMap, PrinterStateReasons, Properties, Provider, RenderingHints, SimpleBindings,
  TabularDataSupport, TreeMap, UIDefaults, WeakHashMap

### Methods - Static

- `static <K, V> Map<K,V> copyOf(Map<? extends K,? extends V> map)`
    - Returns an unmodifiable Map containing the entries of the given Map.
- `static <K, V> Map.Entry<K,V> entry(K k, V v)`
    - Returns an unmodifiable Map.Entry containing the given key and value.
- `static <K, V> Map<K,V> of()`
    - Returns an unmodifiable map containing zero mappings.
- `static <K, V> Map<K,V> of(K k1, V v1)`
    - Returns an unmodifiable map containing a single mapping.
- `static <K, V> Map<K,V> ofEntries(Map.Entry<? extends K,? extends V>... entries)`
    - Returns an unmodifiable map containing keys and values extracted from the given entries.

### Methods - Instance

#### Size & State

- `boolean isEmpty()`
    - Returns true if this map contains no key-value mappings.
- `int size()`
    - Returns the number of key-value mappings in this map.
- `void clear()`
    - Removes all of the mappings from this map (optional operation).

#### Adding / Putting

- `V put(K key, V value)`
    - Associates the specified value with the specified key in this map (optional operation).
- `default V putIfAbsent(K key, V value)`
    - If the specified key is not already associated with a value (or is mapped to null) associates it with the given
      value and returns null, else returns the current value.
- `void putAll(Map<? extends K,? extends V> m)`
    - Copies all the mappings from the specified map to this map (optional operation).

#### Getting

- `V get(Object key)`
    - Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key.
- `default V getOrDefault(Object key, V defaultValue)`
    - Returns the value to which the specified key is mapped, or defaultValue if this map contains no mapping for the
      key.

#### Removing

- `V remove(Object key)`
    - Removes the mapping for a key from this map if it is present (optional operation).
- `default boolean remove(Object key, Object value)`
    - Removes the entry for the specified key only if it is currently mapped to the specified value.

#### Replacing

- `default V replace(K key, V value)`
    - Replaces the entry for the specified key only if it is currently mapped to some value.
- `default boolean replace(K key, V oldValue, V newValue)`
    - Replaces the entry for the specified key only if currently mapped to the specified value.
- `default void replaceAll(BiFunction<? super K,? super V,? extends V> function)`
    - Replaces each entry's value with the result of invoking the given function on that entry until all entries have
      been processed or the function throws an exception.

#### Computing / Merging

- `default V compute(K key, BiFunction<? super K,? super V,? extends V> remappingFunction)`
    - Attempts to compute a mapping for the specified key and its current mapped value (or null if there is no current
      mapping).
- `default V computeIfAbsent(K key, Function<? super K,? extends V> mappingFunction)`
    - If the specified key is not already associated with a value (or is mapped to null), attempts to compute its value
      using the given mapping function and enters it into this map unless null.
- `default V computeIfPresent(K key, BiFunction<? super K,? super V,? extends V> remappingFunction)`
    - If the value for the specified key is present and non-null, attempts to compute a new mapping given the key and
      its current mapped value.
- `default V merge(K key, V value, BiFunction<? super V,? super V,? extends V> remappingFunction)`
    - If the specified key is not already associated with a value or is associated with null, associates it with the
      given non-null value.

#### Querying

- `boolean containsKey(Object key)`
    - Returns true if this map contains a mapping for the specified key.
- `boolean containsValue(Object value)`
    - Returns true if this map maps one or more keys to the specified value.

#### Views / Iterating

- `Set<K> keySet()`
    - Returns a Set view of the keys contained in this map.
- `Set<Map.Entry<K,V>> entrySet()`
    - Returns a Set view of the mappings contained in this map.
    -
    ```java
    for (Map.Entry<Integer, String> entry : map.entrySet()) {
      System.out.println("entry = " + entry);
    }
    ```
- `Collection<V> values()`
    - Returns a Collection view of the values contained in this map.
- `default void forEach(BiConsumer<? super K,? super V> action)`
    - Performs the given action for each entry in this map until all entries have been processed or the action throws an
      exception.

#### Object Methods

- `boolean equals(Object o)`
    - Compares the specified object with this map for equality.
- `int hashCode()`
    - Returns the hash code value for this map.

### Map implementation

The Map interface has many implementations.

1. HashMap https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
2. LinkedHashMap https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
3. IdentityHashMap https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/IdentityHashMap.html

Choose depending upon specific needs

- HashMap: An object that maps keys to values, cannot contain duplicate keys, permits null values and the null key
- LinkedHashMap: basically a HashMap, while maintaining the insertion order
- IdentityHashMap: It is not a general-purpose Map implementation. Very rarely used. Refer official docs.

#### HashMap Class

`Class HashMap<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

##### Implemented Interfaces

- Serializable, Cloneable, Map<K,V>

##### Subclasses

- LinkedHashMap, PrinterStateReasons

##### Constructors

- `HashMap()`
    - Constructs an empty HashMap with the default initial capacity (16) and the default load factor (0.75).
- `HashMap(int initialCapacity)`
    - Constructs an empty HashMap with the specified initial capacity and the default load factor (0.75).
- `HashMap(int initialCapacity, float loadFactor)`
    - Constructs an empty HashMap with the specified initial capacity and load factor.
- `HashMap(Map<? extends K,? extends V> m)`
    - Constructs a new HashMap with the same mappings as the specified Map.

#### LinkedHashMap Class

`Class LinkedHashMap<K,V>`

- K - the type of keys maintained by this map
- V - the type of mapped values

##### Implemented Interfaces

- Serializable, Cloneable, Map<K,V>

##### Constructors

- `LinkedHashMap()`
    - Constructs an empty insertion-ordered LinkedHashMap instance with the default initial capacity (16) and load
      factor (0.75).
- `LinkedHashMap(int initialCapacity)`
    - Constructs an empty insertion-ordered LinkedHashMap instance with the specified initial capacity and a default
      load factor (0.75).
- `LinkedHashMap(int initialCapacity, float loadFactor)`
    - Constructs an empty insertion-ordered LinkedHashMap instance with the specified initial capacity and load factor.
- `LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)`
    - Constructs an empty LinkedHashMap instance with the specified initial capacity, load factor and ordering mode.
- `LinkedHashMap(Map<? extends K,? extends V> m)`
    - Constructs an insertion-ordered LinkedHashMap instance with the same mappings as the specified map.
