# _part_08_streams

<!-- TOC -->
* [_part_08_streams](#_part_08_streams)
  * [Collector Interface](#collector-interface)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
<!-- TOC -->

## Collector Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/Collector.html

`Interface Collector<T,A,R>`

- T - the type of input elements to the reduction operation
- S - the mutable accumulation type of the reduction operation (often hidden as an implementation detail)
- R - the result type of the reduction operation

### Methods - Static

- `static <T, A, R> Collector<T, A, R> of(Supplier<A> supplier, BiConsumer<A, T> accumulator, BinaryOperator<A> combiner, Function<A, R> finisher, Collector.Characteristics... characteristics)`
- `static <T, R, R> Collector<T, R, R> of(Supplier<R> supplier, BiConsumer<R, T> accumulator, BinaryOperator<R> combiner, Collector.Characteristics... characteristics)`

### Methods - Instance

- `BiConsumer<A, T> accumulator()`
- `Set<Collector.Characteristics> characteristics()`
- `BinaryOperator<A> combiner()`
- `Function<A, R> finisher()`
- `Supplier<A> supplier()`
