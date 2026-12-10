# Round 1 · Iglu

**45 points · 45 minutes** · code in `src/eidip/iglu/` · check with `./gradlew round1`

| Part | Topic | Points | Suggested time |
| --- | --- | --- | --- |
| 1 | Predict the output | 8 | 8 min |
| 2 | Recursion on ice floe lists | 15 | 15 min |
| 3 | Undo history for an igloo | 22 | 22 min |

The parts are independent, so you can do them in any order. If a part blocks you, move on and come back later.

---

## Part 1 · Predict the output (8 P.)

Write down on paper what each snippet prints, then put the exact text into the matching constant in `Predictions.java`, e.g. `public static final String Q1 = "A1 A1 2 2";`. Use single spaces between tokens. Upper and lower case don't matter. **Don't run the snippets.**

### Q1 · Constructor order and field hiding (2 P.)

```java
class A {
    int x = 1;
    A() { show(); }
    void show() { System.out.print("A" + x + " "); }
    int get() { return x; }
}

class B extends A {
    int x = 2;
    B() { super(); show(); }
    @Override
    void show() { System.out.print("B" + x + " "); }
}

// in main:
A a = new B();
System.out.print(a.x + " " + a.get());
```

### Q2 · Overloading vs. overriding (2 P.)

```java
class P {
    String m(P p) { return "PP"; }
}

class Q extends P {
    @Override
    String m(P p) { return "QP"; }
    String m(Q q) { return "QQ"; }
}

// in main:
P p = new Q();
Q q = new Q();
System.out.print(p.m(q) + " " + q.m(p) + " " + q.m(q));
```

### Q3 · Call by value with an array (2 P.)

```java
static void f(int[] a, int n) {
    a[0] = 9;
    a = new int[] {7};
    a[0] = 8;
    n = 5;
}

// in main:
int[] arr = {1, 2};
int n = 1;
f(arr, n);
System.out.print(arr[0] + " " + n);
```

### Q4 · `char` arithmetic (2 P.)

```java
char c = 'a';
c += 2;
System.out.print(('a' + 1) + "" + c + (char) ('a' + 1));
```

---

## Part 2 · Recursion on ice floe lists (15 P.)

A row of ice floes is a singly linked list of `Floe` nodes (given). It works like the `List` class from lecture 07: `info` is the value, `next` is the rest of the list, and `null` is the empty list. `Floe.of(3, 1, 4)` builds `[3, 1, 4]`.

Implement the three static methods in `IceLists.java`.

> **Rule:** solve every method **recursively**. `for` and `while` are not allowed in `IceLists.java`, and the tests check this. Private recursive helper methods are fine.

**2a · `countAbove(Floe l, int limit)` (3 P.)**
Returns how many floes have `info > limit`.

**2b · `withoutAbove(Floe l, int limit)` (6 P.)**
Returns a **new** list with all floes whose `info <= limit`, in their original order. The original list must stay **unchanged**, and the result must consist of **new nodes only**. It may not reuse any node of the input.

**2c · `mergeSorted(Floe a, Floe b)` (6 P.)**
`a` and `b` are both sorted in ascending order, and either of them may be empty. Return a new ascending list with all values of both lists, duplicates included. Neither input may be changed, and again the result must consist of new nodes only.

| Call | Result |
| --- | --- |
| `countAbove([3, 1, 4, 1, 5], 2)` | `3` |
| `withoutAbove([3, 1, 4, 1, 5], 3)` | `[3, 1, 1]` and the original is still `[3, 1, 4, 1, 5]` |
| `withoutAbove([8, 9], 3)` | `null` (empty list) |
| `mergeSorted([1, 4, 7], [2, 3, 8, 9])` | `[1, 2, 3, 4, 7, 8, 9]` |
| `mergeSorted(null, [5, 6])` | a copy of `[5, 6]` made of new nodes |

---

## Part 3 · Undo history for an igloo (22 P.)

An `Igloo` (given) stores a number of ice blocks. `removeBlocks(n)` throws an `IllegalStateException` if fewer than `n` blocks are left.

The abstract class `Command` (given) describes a change that can be undone. It stores a non-negative `amount` and declares:

- `boolean apply(Igloo igloo)` returns `true` if the change was made, and `false` if it can't be made. In that case the igloo stays unchanged.
- `void undo(Igloo igloo)` reverts a previous **successful** `apply` on the same igloo.

### 3a · Two commands (6 P.)

Implement the methods in the subclasses:

| Class | `apply` | `undo` |
| --- | --- | --- |
| `Build(amount)` | adds `amount` blocks and returns `true` | removes them again |
| `Melt(amount)` | if the igloo has at least `amount` blocks, removes them and returns `true`. Otherwise returns `false` without changing anything and **without throwing an exception** | adds them back |

### 3b · `History`: an array stack of commands (16 P.)

`History(Igloo igloo)` manages an undo stack (Stapel, LIFO) for exactly one igloo. Use an **array** of `Command`, not `java.util`. Start with **capacity 2**.

- `boolean execute(Command command)`: `null` returns `false`. Otherwise call `command.apply(igloo)`. Push the command onto the stack **only if** `apply` returned `true`. Return the result of `apply`.
- `boolean undo()`: if the stack is empty, return `false`. Otherwise pop the top command, call its `undo` on the igloo and return `true`.
- `int size()`: number of commands on the stack.
- `int capacity()`: current length of the array.

Resize the array like the array stack in lecture 08:

- **Grow:** if the array is full when you push, first resize to **twice** the capacity.
- **Shrink:** after a pop, if `capacity > 4` and `size <= capacity / 4`, resize to **half** the capacity.

`History` must work with **any** subclass of `Command`, including ones you have never seen. The tests use an anonymous subclass.

### Example

```text
Igloo with 0 blocks, empty history (capacity 2)
execute(new Build(5))   → true    blocks 5    size 1
execute(new Melt(9))    → false   blocks 5    size 1   (not pushed)
execute(new Melt(3))    → true    blocks 2    size 2
execute(new Build(10))  → true    blocks 12   size 3   capacity 4
undo()                  → true    blocks 2    (Build(10) undone)
undo()                  → true    blocks 5    (Melt(3) undone)
undo()                  → true    blocks 0
undo()                  → false
```

---

<sub>New practice material for a study group, not an official TUM exam. Concepts follow the EiDiP lectures 04–12. See the topic table in the [README](../README.md).</sub>
