# _part_08_streams

<!-- TOC -->
* [_part_08_streams](#_part_08_streams)
  * [Stream Interface](#stream-interface)
    * [Superinterfaces](#superinterfaces)
    * [Methods - Static](#methods---static)
    * [Methods - Instance](#methods---instance)
      * [Intermediate operations](#intermediate-operations)
      * [Terminal operations](#terminal-operations)
    * [Methods - Default](#methods---default)
      * [Intermediate operations](#intermediate-operations-1)
      * [Terminal operations](#terminal-operations-1)
<!-- TOC -->

## Stream Interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/BaseStream.html

`Interface Stream<T>`

- T - the type of the stream elements

### Superinterfaces

- AutoCloseable, BaseStream<T,Stream<T>>

### Methods - Static

- `static <T> Stream<T> empty()`
- `static <T> Stream<T> of(T... values)`
- `static <T> Stream<T> of(T t)`
- `static <T> Stream<T> concat(Stream<? extends T> a, Stream<? extends T> b)`
- `static <T> Stream.Builder<T> builder()`
- `static <T> Stream<T> generate(Supplier<? extends T> s)`
- `static <T> Stream<T> iterate(T seed, Predicate<? super T> hasNext, UnaryOperator<T> next)`
- `static <T> Stream<T> iterate(T seed, UnaryOperator<T> f)`
- `static <T> Stream<T> ofNullable(T t)`

### Methods - Instance

#### Intermediate operations

- `Stream<T> distinct()`
- `Stream<T> filter(Predicate<? super T> predicate)`
- `Stream<T> limit(long maxSize)`
- `Stream<T> skip(long n)`
- `Stream<T> sorted()`
- `Stream<T> sorted(Comparator<? super T> comparator)`
- `<R> Stream<R> map(Function<? super T,? extends R> mapper)`
- `IntStream mapToInt(ToIntFunction<? super T> mapper)`
- `LongStream mapToLong(ToLongFunction<? super T> mapper)`
- `DoubleStream mapToDouble(ToDoubleFunction<? super T> mapper)`
- `<R> Stream<R> flatMap(Function<? super T,? extends Stream<? extends R>> mapper)`
- `IntStream flatMapToInt(Function<? super T,? extends IntStream> mapper)`
- `LongStream flatMapToLong(Function<? super T,? extends LongStream> mapper)`
- `DoubleStream flatMapToDouble(Function<? super T,? extends DoubleStream> mapper)`
- `Stream<T> peek(Consumer<? super T> action)`

#### Terminal operations

- `long count()`
- `Object[] toArray()`
- `<A> A[] toArray(IntFunction<A[]> generator)`
- `Optional<T> max(Comparator<? super T> comparator)`
- `Optional<T> min(Comparator<? super T> comparator)`
- `void forEach(Consumer<? super T> action)`
- `void forEachOrdered(Consumer<? super T> action)`
- `Optional<T> findFirst()`
- `Optional<T> findAny()`
- `boolean allMatch(Predicate<? super T> predicate)`
- `boolean anyMatch(Predicate<? super T> predicate)`
- `boolean noneMatch(Predicate<? super T> predicate)`
- `T reduce(T identity, BinaryOperator<T> accumulator)`
- `Optional<T> reduce(BinaryOperator<T> accumulator)`
- `<U> U reduce(U identity, BiFunction<U,? super T,U> accumulator, BinaryOperator<U> combiner)`
- `<R, A> R collect(Collector<? super T,A,R> collector)`
- `<R> R collect(Supplier<R> supplier, BiConsumer<R,? super T> accumulator, BiConsumer<R,R> combiner)`

### Methods - Default

#### Intermediate operations

- `default Stream<T> dropWhile(Predicate<? super T> predicate)`
- `default Stream<T> takeWhile(Predicate<? super T> predicate)`
- `default <R> Stream<R> mapMulti(BiConsumer<? super T,? super Consumer<R>> mapper)`
- `default IntStream mapMultiToInt(BiConsumer<? super T,? super IntConsumer> mapper)`
- `default LongStream mapMultiToLong(BiConsumer<? super T,? super LongConsumer> mapper)`
- `default DoubleStream mapMultiToDouble(BiConsumer<? super T,? super DoubleConsumer> mapper)`

#### Terminal operations

- `default List<T> toList()`