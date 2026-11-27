# _part_08_streams

<!-- TOC -->
* [_part_08_streams](#_part_08_streams)
  * [BaseStream Interface](#basestream-interface)
    * [Superinterfaces](#superinterfaces)
    * [Subinterfaces](#subinterfaces)
    * [Methods](#methods)
<!-- TOC -->

## BaseStream Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/BaseStream.html

`Interface BaseStream<T,S extends BaseStream<T,S>>`

- T - the type of the stream elements
- S - the type of the stream implementing BaseStream

### Superinterfaces

- AutoCloseable

### Subinterfaces

- DoubleStream, IntStream, LongStream, Stream<T>

### Methods

- `void close()` - from AutoCloseable
- `boolean isParallel()`
- `S parallel()`
- `S sequential()`
- `Iterator<T> iterator()`
- `Spliterator<T> spliterator()`
- `S unordered()`
- `boolean onClose(Runnable closeHandler)`