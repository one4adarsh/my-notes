# _part_03_collection

<!-- TOC -->
* [_part_03_collection](#_part_03_collection)
  * [Iterator Interface](#iterator-interface)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Operations](#operations)
<!-- TOC -->

## Iterator Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Iterator.html

- package - `java.util`
- An iterator over a collection
- Iterators allow the caller to remove elements from the underlying collection during the iteration with well-defined semantics

`Interface Iterator<E>`

- E - the type of elements returned by this iterator

### Subinterfaces

- EventIterator, ListIterator<E>, PrimitiveIterator<T,T_CONS>, PrimitiveIterator.OfDouble, PrimitiveIterator.OfInt,
  PrimitiveIterator.OfLong, XMLEventReader

### Implementing Classes

- BeanContextSupport.BCSIterator, EventReaderDelegate, Scanner

### Operations

- `boolean hasNext()`
    - Returns true if this iterator has more elements to traverse.
- `E next()`
    - Returns the next element from this iterator.
- `default void remove()`
    - Removes the last element returned by this iterator.
    - This method can be called only once per call to next().
- `default void forEachRemaining(Consumer<? super E> action)`
    - Performs the given action for each remaining element until all elements have been processed or the action throws an exception