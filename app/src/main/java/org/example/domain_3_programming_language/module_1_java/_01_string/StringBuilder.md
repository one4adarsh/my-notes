# _part_01_string

<!-- TOC -->
* [_part_01_string](#_part_01_string)
  * [StringBuilder Class](#stringbuilder-class)
  * [Constructor](#constructor)
  * [Methods - Instance](#methods---instance)
<!-- TOC -->

## StringBuilder Class

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html
https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuffer.html

StringBuffer is similar to StringBuilder with one difference:

- StringBuffer is synchronized - methods are thread-safe
- StringBuilder is not synchronized - methods are not thread-safe - faster than StringBuffer

## Constructor

- `StringBuilder()`
- `StringBuilder(int size)`
- `StringBuilder(String str)`
- `StringBuilder(CharSequence chars)`

## Methods - Instance

- `toString()` - converts StringBuilder to String
- `int length()`
- `int capacity()`
- `void ensureCapacity(int minCapacity)`
- `void setLength(int len)`
- `char charAt(int where)`
- `char setCharAt(int where, char ch)`
- `void getChars(int sourceStart, int sou[String.md](String.md)rceEnd, char[] target, int targetStart)`
- `StringBuilder append(String str)`
- `StringBuilder append(int num)`
- `StringBuilder append(Object obj)`
- `StringBuilder insert(int index, String str)`
- `StringBuilder insert(int index, char ch)`
- `StringBuilder insert(int index, Object obj)`
- `StringBuilder reverse()`
- `StringBuilder delete(int startIndex, int endIndex)`
- `StringBuilder deleteCharAt(int index)`
- `StringBuilder replace(int startIndex, int endIndex, String str)`
- `String substring(int startIndex)`
- `String substring(int startIndex, int endIndex)`