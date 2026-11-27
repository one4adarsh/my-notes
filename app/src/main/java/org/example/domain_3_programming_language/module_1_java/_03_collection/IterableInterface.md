# _part_03_collection

<!-- TOC -->
* [_part_03_collection](#_part_03_collection)
  * [Iterable Interface](#iterable-interface)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
<!-- TOC -->

## Iterable Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Iterable.html

- package - `java.lang`
- Implementing this interface allows an object to be the target "for-each loop" statement

`Interface Iterable<T>`

- T - the type of elements returned by the iterator

### Subinterfaces

- BeanContext, BeanContextServices, BlockingDeque<E>, BlockingQueue<E>, Collection<E>, Deque<E>, DirectoryStream<T>,
  EventSet, List<E>, NavigableSet<E>, NodeSetData<T>, Path, Queue<E>, SecureDirectoryStream<T>, Set<E>, SortedSet<E>,
  TransferQueue<E>, XPathNodes

### Implementing Classes

- refer documentation

### Methods

- `default void forEach(Consumer<? super T> action)`
  - Performs the given action for each element of the Iterable until all elements have been processed or the action throws an exception.
- `Iterator<T> iterator()`
    - Returns an iterator over elements of type T.
- `default Spliterator<T> spliterator()`
    - Creates a Spliterator over the elements described by this Iterable.