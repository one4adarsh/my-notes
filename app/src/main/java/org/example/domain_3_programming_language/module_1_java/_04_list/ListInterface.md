# _part_04_list

<!-- TOC -->
* [_part_04_list](#_part_04_list)
  * [List Interface](#list-interface)
    * [Superinterfaces](#superinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
      * [Size & State](#size--state)
      * [Adding Elements](#adding-elements)
      * [Removing Elements](#removing-elements)
      * [Accessing & Modifying by Index](#accessing--modifying-by-index)
      * [Searching](#searching)
      * [Sorting](#sorting)
      * [Iterators & Spliterators](#iterators--spliterators)
      * [Conversion](#conversion)
      * [Object Methods](#object-methods)
      * [Inherited Methods](#inherited-methods)
    * [List implementation](#list-implementation)
      * [ArrayList Class](#arraylist-class)
        * [Implemented Interfaces](#implemented-interfaces)
        * [Subclasses](#subclasses)
        * [Constructors](#constructors)
        * [Methods](#methods)
      * [LinkedList Class](#linkedlist-class)
        * [Implemented Interfaces](#implemented-interfaces-1)
        * [Constructors](#constructors-1)
        * [Methods](#methods-1)
      * [Notes](#notes)
<!-- TOC -->

## List Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html

adds extra features over Collection

- iterate over the elements of a list, fixed by the order in which these elements have been added
- elements of a list have an index

`Interface List<E>`

- E - the type of elements in this list

### Superinterfaces

- Collection<E>, Iterable<E>

### Implementing Classes

- AbstractList, AbstractSequentialList, ArrayList, AttributeList, CopyOnWriteArrayList, LinkedList, RoleList,
  RoleUnresolvedList, Stack, Vector

### Methods - Static

- `static <E> List<E> copyOf(Collection<? extends E> coll)`
    - Returns an unmodifiable List containing the elements of the given Collection, in its iteration order.
- `static <E> List<E> of()`
    - Returns an unmodifiable list containing zero elements.
- `static <E> List<E> of(E e1)`
    - Returns an unmodifiable list containing one element.
- `static <E> List<E> of(E... elements)`
    - Returns an unmodifiable list containing an arbitrary number of elements.

### Methods - Instance

#### Size & State

- `int size()`, `boolean isEmpty()`
    - Get the number of elements in this list, list contains no elements
- `void clear()`
    - Removes all the elements from this list

#### Adding Elements

- `boolean add(E e)`
    - Appends the specified element to the end of this list
- `void add(int index, E element)`
    - Inserts the specified element at the specified position in this list
    - Shifts the element currently at that position (if any) and any subsequent elements to the right
- `boolean addAll(Collection<? extends E> c)`
    - Appends all the elements in the specified collection to the end of this list
    - Returns true if this list changed as a result of the call
- `boolean addAll(int index, Collection<? extends E> c)`
    - Inserts all the elements in the specified collection into this list at the specified position
    - Shifts the element currently at that position (if any) and any subsequent elements to the right
    - Returns true if this list changed as a result of the call

#### Removing Elements

- `boolean remove(Object o)`
    - Removes the first occurrence of the specified element from this list, if it is present
    - Returns true if this list contained the specified element
- `E remove(int index)`
    - Removes the element at the specified position in this list
    - Shifts any subsequent elements to the left
- `boolean removeAll(Collection<?> c)`
    - Removes from this list all of its elements that are contained in the specified collection
    - Returns true if this list changed as a result of the call
- `boolean retainAll(Collection<?> c)`
    - Retains only the elements in this list that are contained in the specified collection
    - Returns true if this list changed as a result of the call

#### Accessing & Modifying by Index

- `E get(int index)`
    - Returns the element at the specified position in this list
- `E set(int index, E element)`
    - Replaces the element at the specified position in this list with the specified element
- `default void replaceAll(UnaryOperator<E> operator)`
    - Replaces each element of this list with the result of applying the operator to that element
- `List<E> subList(int fromIndex, int toIndex)`
    - Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, exclusive
    - If fromIndex and toIndex are equal, the returned list is empty

#### Searching

- `int indexOf(Object o)`
    - Returns the index of the first occurrence of the specified element in this list, or -1 if this list does not contain the element
- `int lastIndexOf(Object o)`
    - Returns the index of the first occurrence of the specified element in this list, or -1 if this list does not contain the element
- `boolean contains(Object o)`
    - Contains the specified element
- `boolean containsAll(Collection<?> c)`
    - Returns true if this list contains all the elements of the specified collection

#### Sorting

- `default void sort(Comparator<? super E> c)`
    - Sorts this list according to the order induced by the specified Comparator `Collections.sort()`
    - This list must be modifiable, but need not be resizable

#### Iterators & Spliterators

- `Iterator<E> iterator()`
    - Iterator over the elements in this list in proper sequence
- ListIterator<E> listIterator()
    - Returns a list iterator over the elements in this list
- ListIterator<E> listIterator(int index)
    - Returns a list iterator over the elements in this list, starting at the specified position in the list
- `default Spliterator<E> spliterator()`
    - Creates a Spliterator over the elements in this list

#### Conversion

- `Object[] toArray()`
    - Array containing all the elements in this list in proper sequence
    - method acts as bridge between array-based and collection-based APIs
- `<T> T[] toArray(T[] a)`
    - Array containing all the elements in this list in proper sequence
    - the runtime type of the returned array is that of the specified array

#### Object Methods

- `boolean equals(Object o)`
    - Compares the specified object with this list for equality
    - equal if they contain the same elements in the same order
- `int hashCode()`
    - Returns the hash code value for this list

#### Inherited Methods

- Methods declared in interface java.util.Collection
    - `stream`,`parallelStream`, `removeIf`, `toArray`
- Methods declared in interface java.lang.Iterable
    - `forEach`

### List implementation

The List interface has 2 implementations.

1. ArrayList https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html
2. LinkedList https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedList.html

Choose depending upon specific needs

- Array: Fixed size. If insertion or deletion is not required, array is the most efficient data structure
- ArrayList : Random access through an index without inserting or removing elements at the beginning
- LinkedList: Requires the insertion or deletion of elements at the beginning of the list

#### ArrayList Class

`Class ArrayList<E>`

- E - the type of elements in this list

##### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, List<E>, RandomAccess

##### Subclasses

- AttributeList, RoleList, RoleUnresolvedList

##### Constructors

- `ArrayList()`
    - Creates an empty list with the default initial capacity(10)
- `ArrayList(initialCapacity: int)`
    - Creates an empty list with the specified initial capacity
- `ArrayList(c: Collection<? extends E>)`
    - Creates an array list from an existing collection
    - In the order they are returned by the collection's iterator.

##### Methods

- `trimToSize(): void`
    - Trims the capacity of this ArrayList instance to be the list’s current size

#### LinkedList Class

`Class LinkedList<E>`

- E - the type of elements held in this collection

##### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, Deque<E>, List<E>, Queue<E>

##### Constructors

- `LinkedList()`
    - Creates a default empty linked list
- `LinkedList(c: Collection<? extends E>)`
    - Creates a linked list from an existing collection

##### Methods

- `void addFirst(element: E)`
    - Adds the element to the head of this list
- `void addLast(element: E)`
    - Adds the element to the tail of this list
- `E getFirst()`
    - Returns the first element from this list
- `E getLast()`
    - Returns the last element from this list
- `E removeFirst()`
    - Returns and removes the first element from this list
- `E removeLast()`
    - Returns and removes the last element from this list

#### Notes

- The get(i) method is available for a linked list, but it is a time-consuming operation.

very inefficient

```
for (int i = 0; i < list.size(); i++) 
  process list.get(i);
}
```

efficient

```
for (listElementType e: list) { 
  process e;
}
```

```
list.forEach(e −>
  process e
)
```
