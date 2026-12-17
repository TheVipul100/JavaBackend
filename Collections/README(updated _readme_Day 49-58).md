# Java Collections Learning Log (Days 49–58)

Hands-on practice from my Java learning journey, working through the **Collections Framework**: `ArrayList`, `LinkedList`, `HashSet`, `TreeSet`, `LinkedHashSet` and `HashMap`. The focus is on understanding how collections store, compare and retrieve objects through small Java experiments.

The folders are organized by learning day and topic. Driver classes contain runnable examples, and supporting classes model objects used in those experiments.

---

## Index

| Day | Topic | Folder |
|-----|-------|--------|
| 49 | Why Collections? ArrayList basics | [day49](day49) |
| 50 | Looking inside ArrayList (capacity, debugger) | [day50](day50) |
| 51 | ArrayList menu app, Scanner pitfalls | [day51](day51) |
| 52 | LinkedList (doubly linked list) | [LinkedList/day52](LinkedList/day52) |
| 53 | HashSet basics: hashCode, bucket index, collisions | [Set/day53](Set/day53) |
| 54 | Load factor, resizing, equals/hashCode contract, treeification | [hashSetday54/reHashing](hashSetday54/reHashing) |

| 55 | HashSet with custom Customer objects | [day55](day55LinkedHashset/day55) |
| 56 | TreeSet, natural ordering and Comparable | [Day 56](day56TreeSet) |
| 57 | Custom ordering, tie-breaking and LinkedHashSet | [Day 57](day57LinkedHashSetandTreeset) |
| 58 | HashMap basics and mutable keys | [day58/hashMap](day58/hashMap) |

---

## Repository structure

```
.
├── README.md
├── day49/
│   └── src/
│       ├── ArrayListExp1.java
│       ├── Driver.java
│       └── practice/
│           ├── ArrayListPract.java
│           └── ArrayListPract2.java
├── day50/
│   └── src/
│       └── Driver.java
├── day51/
│   └── src/
│       └── arraylist/
│           ├── ArrayListMenu.java
│           ├── Driver.java
│           ├── Driver1.java
│           └── Driver2.java
├── LinkedList/
│   └── day52/
│       ├── Driver.java
│       ├── Driver2.java
│       └── Practice/
│           └── Driver.java
├── Set/
│   └── day53/
│       ├── Driver.java
│       ├── hashSet.java
│       ├── PracticeHashSet/
│       │   └── Driver.java
│       └── hashSetCollision/
│           └── Driver.java
├── hashSetday54/
│   └── reHashing/
│       ├── Driver1.java
│       ├── Driver3.java
│       ├── Student.java
│       ├── HashSet/
│       │   ├── Driver.java
│       │   └── Driver1.java
│       └── treeification/
│           ├── Driver.java
│           └── Employee.java
├── day55LinkedHashset/
│   └── day55/
│       ├── Customer.java
│       └── Driver2.java
├── day56TreeSet/
│   ├── Driver.java
│   └── Driver1.java
├── day57LinkedHashSetandTreeset/
│   ├── Driver.java
│   ├── Order.java
│   ├── reversalPrint/
│   │   ├── Driver.java
│   │   └── Order.java
│   └── practiceQuestions/
│       ├── Client.java
│       └── Order.java
└── day58/
    └── hashMap/
        ├── Driver.java
        └── Driver1.java
```

---

## What's inside

### Days 49–51: ArrayList

| Day | File | What it shows |
|---|---|---|
| 49 | `Driver.java` | Storing and filtering data with a plain `int[]`, and why arrays fall short: fixed length once created, and no built-in methods like add or remove. |
| 49 | `ArrayListExp1.java` | Creating an `ArrayList<String>`. Duplicates and `null` are allowed, and insertion order is kept. |
| 49 | `practice/ArrayListPract.java` | `add`, `addFirst`, `get`, `Iterator`, `forEach`, and `remove(int index)` vs `remove(Object o)`. |
| 49 | `practice/ArrayListPract2.java` | Why printing custom objects shows `Class@hashcode`, and how `toString()` fixes it. |
| 50 | `Driver.java` | Adds 15 elements, meant to be run in the **debugger** to watch the internal array fill up and grow. |
| 51 | `ArrayListMenu.java` | A menu-driven console app covering add, insert, get, remove, search, `Iterator` removal, and a `ConcurrentModificationException` demo. |
| 51 | `Driver.java` | `Scanner` input, the `nextInt()` + `nextLine()` bug, capacity vs size vs `modCount`. |
| 51 | `Driver1.java` | How `remove(i)` and `add(i, x)` shift elements. |
| 51 | `Driver2.java` | A custom class in an `ArrayList`, `toString()`, and the initial-capacity constructor. |

### Day 52: LinkedList

| File | What it shows |
|---|---|
| `Driver.java` | A `LinkedList` of cities (a **doubly** linked list). Duplicates and `null` are allowed. |
| `Driver2.java` | `add(index, x)` in the middle, `removeLast()` and `addLast()`, and why a middle insert is O(n). |
| `Practice/Driver.java` | Practice questions: `remove(Object)` vs `remove(int)`, `Iterator` removal vs `ConcurrentModificationException`, `ListIterator`, `equals` across list types, and a hand-built `Node` to see how links break. |

### Day 53: HashSet basics

| File | What it shows |
|---|---|
| `Driver.java` | `hashCode()` of `String`s (same content gives the same hash) vs the default `Object.hashCode()` (identity-based; different objects can share a hash). |
| `hashSet.java` | How `HashSet` finds a bucket: `index = (h ^ (h >>> 16)) & (n - 1)`. It is unordered, keeps unique elements, and allows one `null`. |
| `PracticeHashSet/Driver.java` | Prints the bucket index for a few strings. |
| `hashSetCollision/Driver.java` | Adds elements that share a bucket (a collision), plus duplicates that get ignored. |

### Day 54: Load factor, equals/hashCode and treeification

| File | What it shows |
|---|---|
| `Driver3.java` | A custom load factor (`new HashSet<>(16, 0.9f)`), the threshold (16 × 0.9 gives 14), and the trade-off between memory and collisions. |
| `Driver1.java` | Reading a capacity from `Scanner` (work in progress). |
| `Student.java` | `equals()` and `hashCode()` based on `rollNumber`, so two students with the same roll number are stored once. It also has a small `Driver2` with a `main`. |
| `HashSet/Driver.java` | Resizing vs rehashing: when the threshold is crossed, the table doubles and entries are redistributed. |
| `HashSet/Driver1.java` | The equals/hashCode contract: without both overridden, "equal" objects still end up as two entries. |
| `treeification/Driver.java` + `Employee.java` | A hard-coded `hashCode()` forces every employee into one bucket, to see long chains and treeification. |


### Day 55: HashSet with custom objects

| File | What it shows |
|---|---|
| `Customer.java` | Equality and hashing based on first name, last name and email. |
| `Driver2.java` | Adds four customers, including two with identical fields. The expected set size is 3. |

### Day 56: TreeSet and Comparable

| File | What it shows |
|---|---|
| `Driver1.java` | Natural ordering of strings in a TreeSet. |
| `Driver.java` | A custom Customer class implementing `Comparable<Customer>` and comparing cities. Repeated cities are treated as duplicates. |

### Day 57: TreeSet and LinkedHashSet

| File | What it shows |
|---|---|
| `Driver.java` + `Order.java` | Comparing orders by ID and exploring duplicate detection. |
| `reversalPrint/Driver.java` + `Order.java` | Exploring descending ordering by reversing comparison operands. |
| `practiceQuestions/Client.java` + `Order.java` | Comparing LinkedHashSet and TreeSet, experimenting with equality based on order ID and tie-breaking using category. |

### Day 58: HashMap

| File | What it shows |
|---|---|
| `Driver.java` | Key-value pairs, `put()`, `get()`, duplicate values, missing keys and the connection between HashSet and HashMap. |
| `Driver1.java` | Uses an Employee as a key, changes its ID from 101 to 203 and demonstrates why lookup can return `null` even with the same object reference. |

---

## Key concepts and gotchas

### ArrayList
- **Arrays vs ArrayList:** an array's length is fixed once it is created. An `ArrayList` resizes itself and comes with many ready-made methods.
- **Capacity vs size:** *size* is the number of elements. *Capacity* is the length of the hidden array (typically 10 on the first addition to a default ArrayList in OpenJDK, growing by about 50% when full).
- **`remove(int)` vs `remove(Object)`:** `list.remove(2)` removes by index, and `list.remove(Integer.valueOf(2))` removes by value.
- **`ConcurrentModificationException`:** structural modification during a for-each loop can trigger this exception. Use `Iterator.remove()` instead.
- **`Scanner`:** `nextInt()` leaves the newline behind, and closing the `Scanner` inside a loop breaks later reads.

### LinkedList
- It is a **doubly linked list**: each node points to the previous and the next one.
- `addFirst`, `addLast`, `removeFirst` and `removeLast` are O(1).
- `get(i)` and `add(i, x)` in the middle are O(n), because the list has to walk to that position (from whichever end is closer).
- Breaking a link (`a.next = null`) does not delete the node behind it, as long as another reference still points to it.

### HashSet and hashing
- A `HashSet` is backed by a hash table of buckets. Adding an element computes its hash, picks a bucket, and checks for an existing equal element there.
- **Collision:** two elements land in the same bucket. They are chained in that bucket, and `equals()` decides whether they are duplicates.
- **Load factor and threshold:** with the default capacity of 16 and load factor 0.75, the threshold is 12, and the table doubles to 32 when a 13th element is added.
- **Resizing vs rehashing:** resizing is growing the table. After it, entries are redistributed across the larger table (each stays at its index or moves up by the old capacity).
- **equals/hashCode contract:** equal objects must have equal hash codes. Override both together, or `HashSet` can keep duplicates.
- **Treeification:** in Java 8+, when a single bucket gets past 8 entries and the table has at least 64 buckets, the chain becomes a red-black tree. Below 64 buckets, the table resizes instead.

### TreeSet and Comparable

- TreeSet maintains sorted order and uniqueness using natural ordering or a supplied Comparator.
- `compareTo()` returns a negative integer, zero or a positive integer; it is not limited to -1 and 1.
- A comparison result of zero means two elements are equivalent for TreeSet membership, even if their `equals()` method returns false. Ordering consistent with equals is recommended.
- Custom objects need a suitable comparison rule. Without a Comparator, they must be mutually comparable.
- Natural ordering does not support null elements. A null-aware Comparator can support them.
- `add()`, `remove()` and `contains()` take O(log n) time. TreeSet has no indexed `get()` method.

### LinkedHashSet

- Maintains insertion order while using hashing and equality for uniqueness.
- Adding an equal element again does not replace the original element or move it in normal `add()` usage.
- `compareTo()` does not determine duplicates in a LinkedHashSet.

### HashMap

- Keys are unique; values may repeat. Calling `put()` with an existing equal key updates its value.
- Hashing is based on the key, not the value. The stored hash and key equality help identify an entry within a bucket.
- `get()` returns `null` for an absent key, but a key can also explicitly map to null; use `containsKey()` to distinguish them.
- Average lookup and insertion are O(1) with well-distributed hashes. Collisions can increase the cost.
- Fields involved in hashing and equality should remain stable while an object is used as a key.

### Quick comparison

| Structure | `contains` / lookup | Notes |
|---|---|---|
| `ArrayList` | O(n) | O(1) read by index |
| `LinkedList` | O(n) | O(1) at both ends |
| `HashSet` | O(1) average | Unspecified iteration order; hashing and equality |
| `LinkedHashSet` | O(1) average | Insertion order; hashing and equality |
| `TreeSet` | O(log n) | Sorted order; comparison-based uniqueness |
| `HashMap` | O(1) average (`get`, `containsKey`) | Key-value pairs; hashing and equality |

---

## Experiments, mistakes and observations (Days 55–58)

### 1. Equality is not the same as a hash collision

Four Customer objects are inserted into a HashSet. Two have identical fields, so with matching `equals()` and `hashCode()` implementations the expected size is 3. Different objects may share a hash without being duplicates.

### 2. A comparison must be consistent

In my earlier experiment, returning `Integer.MIN_VALUE` for every pair of different IDs makes both `a.compareTo(b)` and `b.compareTo(a)` negative. This violates the Comparable contract. The comparison should return the actual result:

```java
return this.orderId.compareTo(ord.orderId);
```

For descending order, reverse the operands:

```java
return ord.orderId.compareTo(this.orderId);
```

### 3. Tie-breaking changes what TreeSet retains

```java
int result = this.orderId.compareTo(ord.orderId);
if (result == 0) {
    return this.orderCategory.compareTo(ord.orderCategory);
}
return result;
```

With the eight sample orders, comparing only IDs retains six orders; comparing IDs and categories retains all eight. A LinkedHashSet with default identity equality also retains all eight separately created objects, but in insertion order. These are different comparison/equality rules, not interchangeable definitions of uniqueness.

### 4. Changing a HashMap key can break lookup

```java
Employee emp = new Employee(101);
map.put(emp, "vipul");
emp.id = 203;
System.out.println(map.get(emp)); // null
```

In this example `hashCode()` depends on `id`. With the default 16-bucket table, the original hash selects bucket 5 and the changed hash selects bucket 11. The entry is not automatically moved. Restoring the ID to 101 makes it retrievable again in this example. This is a deliberate mutable-key experiment, not a recommended key design.

---

## Requirements and running

- **JDK 21 or newer** (`addFirst` on a `List` was added in Java 21).
- Classes use `static void main(String[] args)` without `public`. This runs without extra flags on **JDK 25+**. On older versions, add `public`.
- Open the project in IntelliJ IDEA or Eclipse, mark each source folder as a source root, and run any class that has a `main`.
- Day 50's `Driver` is meant to be run in **debug mode** with a breakpoint on the last line.

---

## Up next

Further practice with maps, comparators and other collection operations. This README will be updated as new days are added.


