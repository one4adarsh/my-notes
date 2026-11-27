# _part_05_set

<!-- TOC -->
* [_part_05_set](#_part_05_set)
  * [Set Interface](#set-interface)
    * [Superinterfaces](#superinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
      * [Size & State](#size--state)
      * [Adding Elements](#adding-elements)
      * [Removing Elements](#removing-elements)
      * [Querying Elements](#querying-elements)
      * [Iterators & Spliterators](#iterators--spliterators)
      * [Conversion](#conversion)
      * [Object Methods](#object-methods)
      * [Inherited Methods](#inherited-methods)
    * [Set implementation](#set-implementation)
      * [HashSet Class](#hashset-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Subclasses](#subclasses)
        * [Constructors](#constructors)
      * [LinkedHashSet Class](#linkedhashset-class)
        * [Implemented Interfaces](#implemented-interfaces-1)
        * [Constructors](#constructors-1)
<!-- TOC -->

## Set Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Set.html

extra features over Collection

- cannot have duplicates
- adding an element may fail

difference in behavior does not bring any new operations in the Set interface

`Interface Set<E>`

- E - the type of elements maintained by this set

### Superinterfaces

- Collection<E>, Iterable<E>

### Implementing Classes

- AbstractSet, ConcurrentHashMap.KeySetView, ConcurrentSkipListSet, CopyOnWriteArraySet, EnumSet, HashSet,
  JobStateReasons, LinkedHashSet, TreeSet

### Methods - Static

- `static <E> Set<E> copyOf(Collection<? extends E> coll)`
    - Returns an unmodifiable Set containing the elements of the given Collection.
- `static <E> Set<E> of()`
    - Returns an unmodifiable set containing zero elements.
- `static <E> Set<E> of(E e1)`
    - Returns an unmodifiable set containing one element.
- `static <E> Set<E> of(E... elements)`
    - Returns an unmodifiable set containing an arbitrary number of elements.

### Methods - Instance

#### Size & State

- `boolean isEmpty()`
  Returns true if this set contains no elements.
- `int size()`
  Returns the number of elements in this set (its cardinality).
- `void clear()`
  Removes all of the elements from this set (optional operation).

#### Adding Elements

- `boolean add(E e)`
  Adds the specified element to this set if it is not already present (optional operation).
- `boolean addAll(Collection<? extends E> c)`
  Adds all of the elements in the specified collection to this set if they're not already present (optional operation).

#### Removing Elements

- `boolean remove(Object o)`
  Removes the specified element from this set if it is present (optional operation).
- `boolean removeAll(Collection<?> c)`
  Removes from this set all of its elements that are contained in the specified collection (optional operation).
- `boolean retainAll(Collection<?> c)`
  Retains only the elements in this set that are contained in the specified collection (optional operation).

#### Querying Elements

- `boolean contains(Object o)`
  Returns true if this set contains the specified element.
- `boolean containsAll(Collection<?> c)`
  Returns true if this set contains all of the elements of the specified collection.

#### Iterators & Spliterators

- `Iterator<E> iterator()`
  Returns an iterator over the elements in this set.
- `default Spliterator<E> spliterator()`
  Creates a Spliterator over the elements in this set.

#### Conversion

- `Object[] toArray()`
  Returns an array containing all of the elements in this set.
- `<T> T[] toArray(T[] a)`
  Returns an array containing all of the elements in this set; the runtime type of the returned array is that of the
  specified array.

#### Object Methods

- `boolean equals(Object o)`
  Compares the specified object with this set for equality.
- `int hashCode()`
  Returns the hash code value for this set.

#### Inherited Methods

- Methods declared in interface java.util.Collection
    - `stream`,`parallelStream`, `removeIf`, `toArray`
- Methods declared in interface java.lang.Iterable
    - `forEach`

### Set implementation

The Set interface has 2 implementation.

1. HashSet https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashSet.html
2. LinkedHashSet https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashSet.html

Choose depending upon specific needs

- HashSet: Store unique objects
- LinkedHashSet: Store unique objects, while maintaining the insertion order

#### HashSet Class

`Class HashSet<E>`

- E - the type of elements maintained by this set

##### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, Set<E>

##### Subclasses

- JobStateReasons, LinkedHashSet

##### Constructors

- `HashSet()`
    - Constructs a new, empty set
    - Default initial capacity (16) and load factor (0.75)
- `HashSet(initialCapacity: int)`
    - Constructs a new, empty set with specified initial capacity
    - Default load factor (0.75)
- `HashSet(initialCapacity: int, loadFactor: float)`
    - Constructs a new, empty set with specified initial capacity and load factor
- `HashSet(c: Collection<? extends E>)`
    - Constructs a new set containing the elements in the specified collection

#### LinkedHashSet Class

`Class LinkedHashSet<E>`

- E - the type of elements maintained by this set

##### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, Set<E>

##### Constructors

- `LinkedHashSet()`
    - Constructs a new, empty linked hash set
    - Default initial capacity (16) and load factor (0.75)
- `LinkedHashSet(initialCapacity: int)`
    - Constructs a new, empty linked hash set with the specified initial capacity
    - Default load factor (0.75)
- `LinkedHashSet(initialCapacity: int, loadFactor: float)`
    - Constructs a new, empty linked hash set with the specified initial capacity and load factor
- `LinkedHashSet(c: Collection<? extends E>)`
    - Constructs a new linked hash set with the same elements as the specified collection.