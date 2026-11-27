# _part_03_collection

<!-- TOC -->

* [_part_03_collection](#_part_03_collection)
    * [Comparable Interface](#comparable-interface)
        * [Subinterfaces](#subinterfaces)
        * [Implementing Classes](#implementing-classes)
        * [Methods](#methods)

<!-- TOC -->

## Comparable Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Comparable.html

- package - `java.lang`
- This interface imposes a total ordering on the objects of each class that implements it
- This ordering is referred to as the class's natural ordering
- The class's `compareTo()` method is referred to as its natural comparison method
- The classes Byte, Short, Integer, Long, Float, Double, Character, BigInteger, BigDecimal, Calendar, String, Calendar
  and Date all implement the Comparable interface

`Interface Comparable<T>`

- T - the type of objects that this object may be compared to

### Subinterfaces

- ArrayType, ByteValue, CharValue, ChronoLocalDate, ChronoLocalDateTime<D>, Chronology, ChronoZonedDateTime<D>,
  ClassType, Delayed, DoubleValue, Field, FloatValue, IntegerValue, InterfaceType, LocalVariable, Location, LongValue,
  Method, Name, Path, ProcessHandle, ReferenceType, RunnableScheduledFuture<V>, ScheduledFuture<V>, ShortValue

### Implementing Classes

- refer documentation

### Methods

- `int compareTo(T o)`
    - Compares this object with the specified object for order