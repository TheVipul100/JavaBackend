# Java Collections Learning Log (Days 49–54)

Hands-on practice from my Java learning journey, working through the **Collections Framework**: `ArrayList`, then `LinkedList`, then `HashSet` and how hashing works underneath.

Every folder is one day. Each class is runnable and has short notes in its comments.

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
└── hashSetday54/
    └── reHashing/
        ├── Driver1.java
        ├── Driver3.java
        ├── Student.java
        ├── HashSet/
        │   ├── Driver.java
        │   └── Driver1.java
        └── treeification/
            ├── Driver.java
            └── Employee.java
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
| `Driver.java` | `hashCode()` of `String`s (same content gives the same hash) vs the default `Object.hashCode()` (different for each object). |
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

---

## Key concepts and gotchas

### ArrayList
- **Arrays vs ArrayList:** an array's length is fixed once it is created. An `ArrayList` resizes itself and comes with many ready-made methods.
- **Capacity vs size:** *size* is the number of elements. *Capacity* is the length of the hidden array (default 10 in OpenJDK, growing by about 50% when full).
- **`remove(int)` vs `remove(Object)`:** `list.remove(2)` removes by index, and `list.remove(Integer.valueOf(2))` removes by value.
- **`ConcurrentModificationException`:** changing a list inside a for-each loop fails fast. Use `Iterator.remove()` instead.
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

### Quick comparison

| Structure | `contains` / lookup | Notes |
|---|---|---|
| `ArrayList` | O(n) | O(1) read by index |
| `LinkedList` | O(n) | O(1) at both ends |
| `HashSet` | O(1) average | Unordered, needs `hashCode()` and `equals()` |

---

## Requirements and running

- **JDK 21 or newer** (`addFirst` on a `List` was added in Java 21).
- Classes use `static void main(String[] args)` without `public`. This runs without extra flags on **JDK 25+**. On older versions, add `public`.
- Open the project in IntelliJ IDEA or Eclipse, mark each source folder as a source root, and run any class that has a `main`.
- Day 50's `Driver` is meant to be run in **debug mode** with a breakpoint on the last line.

---

## Up next

More collections: `TreeSet`, `HashMap` and others. This README will be updated as new days are added.

**Follow along:** [LinkedIn profile link]
