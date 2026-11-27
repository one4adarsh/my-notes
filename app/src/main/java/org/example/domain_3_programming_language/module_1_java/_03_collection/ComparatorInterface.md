# _part_03_collection

<!-- TOC -->
* [_part_03_collection](#_part_03_collection)
  * [Comparator Interface](#comparator-interface)
    * [Implementing Classes](#implementing-classes)
    * [Methods](#methods)
<!-- TOC -->

## Comparator Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Comparator.html

- package - `java.util`
- Used to compare the objects of a class that does not implement Comparable or define a new criteria for comparing objects
- Comparators can be passed to a sort method (such as `Collections.sort` or `Arrays.sort`) to allow precise control over the sort order
- Generally a good idea for comparators to implement Serializable so they can be serialized

`Interface Comparator<T>`

- T - the type of objects that may be compared by this comparator

### Implementing Classes

- Collator, RuleBasedCollator

### Methods

- `int compare(T o1, T o2)`
    - Compares its two arguments for order
        - negative value if a is less than b
        - positive value if a is greater than b
        - zero if they are equal
- `static <T, U extends Comparable<? super U>> Comparator<T> comparing(Function<? super T,? extends U> keyExtractor)`
    - Returns a comparator that compares by the key extracted by the given function.
        - The returned comparator is serializable if the specified function is also serializable.
- `default Comparator<T> thenComparing(Comparator<? super T> other)`
    - Returns a lexicographic-order comparator with another comparator.
        - If this comparator considers two elements equal, i.e. `compare(a, b) == 0`, then the specified comparator is used to determine the order.
        - If this comparator does not consider two elements equal, i.e. `compare(a, b) != 0`, then the specified comparator is not used.
        - This method can be used to chain multiple comparisons together.
- `default Comparator<T> reversed()`
    - Returns a comparator that imposes the reverse ordering of this comparator.
- `static <T extends Comparable<? super T>> Comparator<T> reverseOrder()`
    - Returns a comparator that imposes the reverse of the natural ordering on a collection of objects that implement the Comparable interface.