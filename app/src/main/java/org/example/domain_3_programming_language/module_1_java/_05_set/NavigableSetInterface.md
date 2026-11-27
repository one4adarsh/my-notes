# _part_05_set

<!-- TOC -->
* [_part_05_set](#_part_05_set)
  * [NavigableSet interface](#navigableset-interface)
    * [Superinterfaces](#superinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
      * [Subsetting](#subsetting)
      * [Closest Match (inclusive)](#closest-match-inclusive)
      * [Closest Match (exclusive)](#closest-match-exclusive)
      * [Polling](#polling)
      * [Iterating](#iterating)
    * [NavigableSet implementation](#navigableset-implementation)
      * [TreeSet Class](#treeset-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Constructors](#constructors)
<!-- TOC -->

## NavigableSet interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/NavigableSet.html

extra features over SortedSet

- supports retrieval of elements based on the closest given match to a given value or values

`Interface NavigableSet<E>`

- E - the type of elements maintained by this set

### Superinterfaces

- Collection<E>, Iterable<E>, Set<E>, SortedSet<E>

### Implementing Classes

- ConcurrentSkipListSet, TreeSet

### Methods

It adds new operations -

- methods are overloaded
    - `headSet(toElement, incl)`, `tailSet(fromElement, incl)`, `subSet(fromElement, lowIncl, toElement, highIncl)`
- return the greatest element lesser or equal than, or the lowest element greater or equal than the provided element
    - `ceiling(element)`, `floor(element)`
- return the greater element lesser than, or the lowest element greater than the provided element
    - `lower(element)`, `higher(element)`
- return and removes the lowest or the greatest element of the set
    - `pollFirst()`, `pollLast()`
- iterate over its elements in descending order
    - `descendingIterator()`, `descendingSet()`

#### Subsetting

- `SortedSet<E> headSet(E toElement)`
    - Returns a view of the portion of this set whose elements are strictly less than toElement.
- `NavigableSet<E> headSet(E toElement, boolean inclusive)`
    - Returns a view of the portion of this set whose elements are less than (or equal to, if inclusive is true) toElement.
- `SortedSet<E> tailSet(E fromElement)`
    - Returns a view of the portion of this set whose elements are greater than or equal to fromElement.
- `NavigableSet<E> tailSet(E fromElement, boolean inclusive)`
    - Returns a view of the portion of this set whose elements are greater than (or equal to, if inclusive is true) fromElement.
- `SortedSet<E> subSet(E fromElement, E toElement)`
    - Returns a view of the portion of this set whose elements range from fromElement, inclusive, to toElement, exclusive.
- `NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)`
    - Returns a view of the portion of this set whose elements range from fromElement to toElement.

#### Closest Match (inclusive)

- `E ceiling(E e)`
    - Returns the least element in this set greater than or equal to the given element, or null if there is no such element.
- `E floor(E e)`
    - Returns the greatest element in this set less than or equal to the given element, or null if there is no such element.

#### Closest Match (exclusive)

- `E lower(E e)`
    - Returns the greatest element in this set strictly less than the given element, or null if there is no such element.
- `E higher(E e)`
    - Returns the least element in this set strictly greater than the given element, or null if there is no such element.

#### Polling

- `E pollFirst()`
    - Retrieves and removes the first (lowest) element, or returns null if this set is empty.
- `E pollLast()`
    - Retrieves and removes the last (highest) element, or returns null if this set is empty.

#### Iterating

- `Iterator<E> iterator()`
    - Returns an iterator over the elements in this set, in ascending order.
- `Iterator<E> descendingIterator()`
    - Returns an iterator over the elements in this set, in descending order.
- `NavigableSet<E> descendingSet()`
    - Returns a reverse order view of the elements contained in this set.

### NavigableSet implementation

The SortedSet interface has 1 implementation.

1. TreeSet https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html
    - TreeSet class was retrofitted to implement NavigableSet.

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
    - Sorted according to the natural ordering of its elements
- `TreeSet(c: Collection<? extends E>)`
    - Constructs a new set containing the elements in the specified collection
    - Sorted according to the natural ordering of its elements
- `TreeSet(comparator: Comparator<? super E>)`
    - Constructs a new, empty set sorted according to the specified comparator.
- `TreeSet(s: SortedSet<E>)`
    - Constructs a new set containing the same elements and using the same ordering as the specified sorted set.