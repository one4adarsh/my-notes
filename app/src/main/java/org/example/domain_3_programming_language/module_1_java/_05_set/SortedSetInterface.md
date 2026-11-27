# _part_05_set

<!-- TOC -->
* [_part_05_set](#_part_05_set)
  * [SortedSet Interface](#sortedset-interface)
    * [Superinterfaces](#superinterfaces)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
    * [SortedSet implementation](#sortedset-implementation)
      * [TreeSet Class](#treeset-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Constructors](#constructors)
<!-- TOC -->

## SortedSet Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/SortedSet.html

extra features over Set

- keeps its elements sorted according to a certain comparison logic

`Interface SortedSet<E>`

- E - the type of elements maintained by this set

### Superinterfaces

- Collection<E>, Iterable<E>, Set<E>

### Subinterfaces

- NavigableSet<E>

### Implementing Classes

- ConcurrentSkipListSet, TreeSet

### Methods

It adds new operations -

- `E first()`
    - Returns the first (lowest) element currently in this set.
- `E last()`
    - Returns the last (highest) element currently in this set.
- `SortedSet<E> headSet(E toElement)`
    - Returns a view of the portion of this set whose elements are strictly less than toElement.
- `SortedSet<E> tailSet(E fromElement)`
    - Returns a view of the portion of this set whose elements are greater than or equal to fromElement.
- `SortedSet<E> subSet(E fromElement, E toElement)`
    - Returns a view of the portion of this set whose elements range from fromElement, inclusive, to toElement, exclusive.
- `Comparator<? super E> comparator()`
    - comparator used to order the elements in this set, or null if this set uses the natural ordering of its elements.
- `default Spliterator<E> spliterator()`
    - Creates a Spliterator over the elements in this sorted set.

### SortedSet implementation

The SortedSet interface has 1 implementation.

1. TreeSet https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html

Choose depending upon specific needs

- TreeSet: Store unique objects, elements sorted by their natural order or by an order specified by a Comparator

#### TreeSet Class

`Class TreeSet<E>`

- E - the type of elements maintained by this set

##### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, NavigableSet<E>, Set<E>, SortedSet<E>

##### Constructors

- `TreeSet()`
    - Constructs a new, empty set
    - Sorted accoring to the natural ordering of its elements
- `TreeSet(c: Collection<? extends E>)`
    - Constructs a new set containing the elements in the specified collection
    - Sorted according to the natural ordering of its elements
- `TreeSet(comparator: Comparator<? super E>)`
    - Constructs a new, empty set sorted according to the specified comparator.
- `TreeSet(s: SortedSet<E>)`
    - Constructs a new set containing the same elements and using the same ordering as the specified sorted set.
