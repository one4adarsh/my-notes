# _part_01_string

<!-- TOC -->
* [_part_01_string](#_part_01_string)
  * [CharSequence Interface](#charsequence-interface)
    * [Subinterfaces](#subinterfaces)
    * [Implementing classes](#implementing-classes)
    * [Methods](#methods)
<!-- TOC -->

## CharSequence Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/CharSequence.html

### Subinterfaces

- Name

### Implementing classes

- CharBuffer, Segment, String, StringBuffer, StringBuilder

### Methods

- `char chatAt(int index)`
- `static int compare(CharSequence seqA, CharSequence seqB)`
    - returns
        - 0 if same
        - -ve if A < B
        - +ve if A > B
- `default IntStream chars()`
- `default IntStream codePoints()`
- `default boolean isEmpty()`
- `int length()`
- `CharSequence subSequence(int startIndex, int stopIndex)`
- `String toString()`