# _part_06_queue_deque

<!-- TOC -->
* [_part_06_queue_deque](#_part_06_queue_deque)
  * [Queue interface, Deque interface](#queue-interface-deque-interface)
  * [Queue interface](#queue-interface)
    * [Superinterfaces](#superinterfaces)
    * [Subinterfaces](#subinterfaces)
    * [Implementing Classes](#implementing-classes)
    * [Queue methods - Instance](#queue-methods---instance)
      * [Methods - Throws exception](#methods---throws-exception)
      * [Methods - Returns special value](#methods---returns-special-value)
      * [Inherited Methods](#inherited-methods)
  * [Deque interface](#deque-interface)
    * [Superinterfaces](#superinterfaces-1)
    * [Subinterfaces](#subinterfaces-1)
    * [Implementing Classes](#implementing-classes-1)
    * [Deque methods - Instance](#deque-methods---instance)
      * [First Element (Head)](#first-element-head)
        * [Methods - Throws exception](#methods---throws-exception-1)
        * [Methods - Returns special value](#methods---returns-special-value-1)
      * [Last Element (Tail)](#last-element-tail)
        * [Methods - Throws exception](#methods---throws-exception-2)
        * [Methods - Returns special value](#methods---returns-special-value-2)
      * [Inherited Methods](#inherited-methods-1)
    * [Comparison of Queue and Deque methods](#comparison-of-queue-and-deque-methods)
    * [Comparison of Stack and Deque methods](#comparison-of-stack-and-deque-methods)
  * [Queue and Deque implementation](#queue-and-deque-implementation)
    * [ArrayDeque class](#arraydeque-class)
      * [Implemented Interfaces](#implemented-interfaces)
      * [Constructors](#constructors)
    * [PriorityQueue Class](#priorityqueue-class)
      * [Implemented Interfaces](#implemented-interfaces-1)
      * [Constructors](#constructors-1)
<!-- TOC -->

## Queue interface, Deque interface

`Queue` interface models a queue. `Deque` interface models a double ended queue.
`BlockingQueue`, `BlockingDeque` and `TransferQueue`, are at the intersection of the Collections Framework and
concurrent programming in Java,

Stacks - LIFO, Queues - FIFO

Queue/Deque has four main operations -

- adds an element to the queue, or the stack `push`
- removes an element from the stack, that is, the youngest element added `pop`
- removes an element from the queue, that is, the oldest element added `poll`
- allows you to see the element you will get, but without removing it from the queue of the stack `peek`


- two corner cases to consider
    - A queue may be full and not able to accept more elements
    - A queue may be empty and cannot return an element with a pop, poll, nor the peek operation

## Queue interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Queue.html

`Interface Queue<E>`

- E - the type of elements maintained by this set

### Superinterfaces

- Collection<E>, Iterable<E>

### Subinterfaces

- BlockingDeque<E>, BlockingQueue<E>, Deque<E>, TransferQueue<E>

### Implementing Classes

- AbstractQueue, ArrayBlockingQueue, ArrayDeque, ConcurrentLinkedDeque, ConcurrentLinkedQueue, DelayQueue,
  LinkedBlockingDeque, LinkedBlockingQueue, LinkedList, LinkedTransferQueue, PriorityBlockingQueue, PriorityQueue,
  SynchronousQueue

### Queue methods - Instance

| Method  | Throws exception | Returns special value |
|---------|------------------|-----------------------|
| Insert  | `add(e)`         | `offer(e)`            |
| Remove  | `remove()`       | `poll()`              |
| Examine | `element()`      | `peek()`              |

#### Methods - Throws exception

- `boolean add(E e)`
    - Inserts the specified element into this queue if it is possible to do so immediately without violating capacity
      restrictions, returning true upon success and throwing an IllegalStateException if no space is currently
      available.
- `E remove()`
    - Retrieves and removes the head of this queue.
- `E element()`
    - Retrieves, but does not remove, the head of this queue.

#### Methods - Returns special value

- `boolean offer(E e)`
    - Inserts the specified element into this queue if it is possible to do so immediately without violating capacity
      restrictions.
- `E poll()`
    - Retrieves and removes the head of this queue, or returns null if this queue is empty.
- `E peek()`
    - Retrieves, but does not remove, the head of this queue, or returns null if this queue is empty.

#### Inherited Methods

- Methods declared in interface java.util.Collection
    - `addAll`, `clear`, `contains`, `containsAll`, `equals`, `hashCode`, `isEmpty`, `iterator`, `parallelStream`,
      `remove`, `removeAll`, `removeIf`, `retainAll`, `size`, `spliterator`, `stream`, `toArray`, `toArray`, `toArray`
- Methods declared in interface java.lang.Iterable
    - `forEach`

## Deque interface

https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Deque.html

`Interface Deque<E>`

- E - the type of elements held in this deque

### Superinterfaces

- Collection<E>, Iterable<E>, Queue<E>

### Subinterfaces

- BlockingDeque<E>

### Implementing Classes

- ArrayDeque, ConcurrentLinkedDeque, LinkedBlockingDeque, LinkedList

### Deque methods - Instance

#### First Element (Head)

| Method  | Throws exception | Returns special value |
|---------|------------------|-----------------------|
| Insert  | `addFirst(e)`    | `offerFirst(e)`       |
| Remove  | `removeFirst()`  | `pollFirst()`         |
| Examine | `getFirst()`     | `peekFirst()`         |

##### Methods - Throws exception

- `void addFirst(E e)`
    - Inserts the specified element at the front of this deque if it is possible to do so immediately without violating
      capacity restrictions, throwing an IllegalStateException if no space is currently available.
- `E removeFirst()`
    - Retrieves and removes the first element of this deque.
- `E getFirst()`
    - Retrieves, but does not remove, the first element of this deque.

##### Methods - Returns special value

- `boolean offerFirst(E e)`
    - Inserts the specified element at the front of this deque unless it would violate capacity restrictions.
- `E pollFirst()`
    - Retrieves and removes the first element of this deque, or returns null if this deque is empty.
- `E peekFirst()`
    - Retrieves, but does not remove, the first element of this deque, or returns null if this deque is empty.

#### Last Element (Tail)

| Method  | Throws exception | Returns special value |
|---------|------------------|-----------------------|
| Insert  | `addLast(e)`     | `offerLast(e)`        |
| Remove  | `removeLast()`   | `pollLast()`          |
| Examine | `getLast()`      | `peekLast()`          |

##### Methods - Throws exception

- `void addLast(E e)`
    - Inserts the specified element at the end of this deque if it is possible to do so immediately without violating
      capacity restrictions, throwing an IllegalStateException if no space is currently available.
- `E removeLast()`
    - Retrieves and removes the last element of this deque.
- `E getLast()`
    - Retrieves, but does not remove, the last element of this deque.

##### Methods - Returns special value

- `boolean offerLast(E e)`
    - Inserts the specified element at the end of this deque unless it would violate capacity restrictions.
- `E pollLast()`
    - Retrieves and removes the last element of this deque, or returns null if this deque is empty.
- `E peekLast()`
    - Retrieves, but does not remove, the last element of this deque, or returns null if this deque is empty.

#### Inherited Methods

- Methods declared in interface java.util.Queue
    - `add`, `remove`, `element`, `offer`, `peek`, `poll`
- Methods declared in interface java.util.Collection
    - `clear`, `containsAll`, `equals`, `hashCode`, `isEmpty`, `parallelStream`, `removeAll`, `removeIf`, `retainAll`,
      `size`, `spliterator`, `stream`, `toArray`, `toArray`, `toArray`
- Methods declared in interface java.lang.Iterable
    - `forEach`

### Comparison of Queue and Deque methods

| Queue Method | Equivalent Deque Method |
|--------------|-------------------------|
| add(e)       | addLast(e)              |
| offer(e)     | offerLast(e)            |
| remove()     | removeFirst()           |
| poll()       | pollFirst()             |
| element()    | getFirst()              |
| peek()       | peekFirst()             |

### Comparison of Stack and Deque methods

| Stack Method | Equivalent Deque Method |
|--------------|-------------------------|
| push(e)      | addFirst(e)             |
| pop()        | removeFirst()           |
| peek()       | getFirst()              |

## Queue and Deque implementation

The Queue and Deque interfaces have 3 implementations.

1. ArrayDeque:
    - implements both
    - implementation is backed by an array
    - always accepts new elements
    - https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html
2. LinkedList:
    - implements both
    - implementation is backed by a linked list
    - always accept new elements
    - https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedList.html
3. PriorityQueue:
    - only implements Queue
    - backed by an array that keeps its elements sorted by their natural order or by an order specified by a Comparator
    - the head of this queue is always the least element of the queue with respect to the specified ordering
    - automatically grows as elements are added
    - https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/PriorityQueue.html

### ArrayDeque class

`Class ArrayDeque<E>`

- E - the type of elements held in this deque

#### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, Deque<E>, Queue<E>

#### Constructors

- `ArrayDeque()`
    - Constructs an empty array deque with an initial capacity sufficient to hold 16 elements.
- `ArrayDeque(int numElements)`
    - Constructs an empty array deque with an initial capacity sufficient to hold the specified number of elements.
- `ArrayDeque(Collection<? extends E> c)`
    - Constructs a deque containing the elements of the specified collection, in the order they are returned by the
      collection's iterator.

### PriorityQueue Class

`Class PriorityQueue<E>`

- E - the type of elements held in this deque

#### Implemented Interfaces

- Serializable, Cloneable, Iterable<E>, Collection<E>, Queue<E>

#### Constructors

- `PriorityQueue()`
    - Creates a PriorityQueue with the default initial capacity (11) that orders its elements according to their natural
      ordering.
- `PriorityQueue(int initialCapacity)`
    - Creates a PriorityQueue with the specified initial capacity that orders its elements according to their natural
      ordering.
- `PriorityQueue(int initialCapacity, Comparator<? super E> comparator)`
    - Creates a PriorityQueue with the specified initial capacity that orders its elements according to the specified
      comparator.
- `PriorityQueue(Collection<? extends E> c)`
    - Creates a PriorityQueue containing the elements in the specified collection.
- `PriorityQueue(Comparator<? super E> comparator)`
    - Creates a PriorityQueue with the default initial capacity and whose elements are ordered according to the
      specified comparator.
- `PriorityQueue(PriorityQueue<? extends E> c)`
    - Creates a PriorityQueue containing the elements in the specified priority queue.
- `PriorityQueue(SortedSet<? extends E> c)`
    - Creates a PriorityQueue containing the elements in the specified sorted set.

