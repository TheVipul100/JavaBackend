# Java Collections Learning Log (Days 49–51)

Hands-on practice from my Java learning journey. This section starts the **Collections Framework** and goes deep into `ArrayList`: why it exists, how it grows internally, and the bugs that trip people up.

Every folder is one day. Each class is runnable and has short notes in its comments.

---

## Repository structure

```
.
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
└── day51/
    └── src/
        └── arraylist/
            ├── ArrayListMenu.java
            ├── Driver.java
            ├── Driver1.java
            └── Driver2.java
```

---

## What's inside

### Day 49: Why Collections? ArrayList basics

| File | What it shows |
|---|---|
| `Driver.java` | Storing and filtering data with a plain `int[]`, and why arrays fall short: fixed length once created, and no built-in operations. This is the motivation for the Collections Framework. |
| `ArrayListExp1.java` | Creating an `ArrayList<String>` and adding values. Duplicates and `null` are allowed, and insertion order is preserved. |
| `practice/ArrayListPract.java` | `add`, `addFirst`, `get`, `size`, `isEmpty`, looping with index, `Iterator`, `forEach` (lambda and method reference), and `remove(int index)` vs `remove(Object o)`. |
| `practice/ArrayListPract2.java` | Why printing a list of custom objects shows `Class@hashcode`, and how overriding `toString()` fixes it. |

### Day 50: Looking inside ArrayList

| File | What it shows |
|---|---|
| `Driver.java` | Adds 15 elements, meant to be run with a **debugger breakpoint**. Expanding the list's internal array shows the `null` slots being filled and the array growing once it is full. |

### Day 51: ArrayList operations in depth

| File | What it shows |
|---|---|
| `ArrayListMenu.java` | A menu-driven console app: add, insert at index, get, remove by index, remove by value, search, display, remove all even numbers with an `Iterator`, and a `ConcurrentModificationException` demo. Input errors are handled with `try-catch`. |
| `Driver.java` | Reading input with `Scanner`, the `nextInt()` + `nextLine()` newline bug, replacing an element with `remove` + `add(index, ...)`, and capacity vs size vs `modCount`. |
| `Driver1.java` | How `remove(i)` and `add(i, x)` shift the elements after the index. Best followed in a debugger. |
| `Driver2.java` | A custom class stored in an `ArrayList`, overriding `toString()`, and the `ArrayList(int initialCapacity)` constructor. |

---

## Key concepts and gotchas

- **Arrays vs ArrayList:** an array's length is fixed once it is created. An `ArrayList` resizes itself and comes with many ready-made methods.
- **Capacity vs size:** *size* is how many elements the list holds. *Capacity* is the length of the hidden internal array. In OpenJDK the default capacity is 10 (allocated on the first `add`), and it grows by about 50% when full.
- **`remove(int)` vs `remove(Object)`:** `list.remove(2)` removes the element at index 2. `list.remove(Integer.valueOf(2))` removes the value 2.
- **`indexOf` is a linear scan:** it walks the list and compares with `equals()`, so it is O(n). `contains()` uses it internally.
- **`ConcurrentModificationException`:** changing the list's structure inside a for-each loop makes the iterator fail fast, because `modCount` no longer matches. Use `Iterator.remove()` to remove safely while looping.
- **`modCount`** counts structural changes (add, remove, clear). It does not change on `set()`.
- **`Scanner` pitfalls:**
  - `nextInt()` leaves the newline in the buffer, so a following `nextLine()` returns an empty string.
  - Closing the `Scanner` inside a loop makes the next read throw `IllegalStateException`. A broad `catch (Exception e)` can swallow it and cause an infinite loop.
- **Printing custom objects:** without an overridden `toString()` you get `ClassName@hashcode`. `String`, `Integer` and the other standard classes already override it.

### ArrayList cheat sheet

| Operation | Cost |
|---|---|
| `get(i)` / `set(i, x)` | O(1) |
| `add(x)` at the end | O(1) amortized |
| `add(i, x)` / `remove(i)` in the middle | O(n), because elements shift |
| `indexOf` / `contains` / `remove(Object)` | O(n) |

**Use it when** you mostly read by index. **Avoid it when** you insert or remove in the middle often.

---

## Requirements and running

- **JDK 21 or newer** (`addFirst` on a `List` was added in Java 21).
- Classes use `static void main(String[] args)` without `public`. This runs without extra flags on **JDK 25+**. On older versions, change it to `public static void main`.
- Open the project in IntelliJ IDEA or Eclipse, mark each `src` folder as a source root, and run any class that has a `main` method.
- `Driver` (day 50) is meant to be run in **debug mode** with a breakpoint on the last line.

---

## Up next

More collections and framework internals. This README will be updated as new days are added.

**Follow along:** [LinkedIn profile link]
