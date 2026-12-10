# Review 1 · Iglu (15 min)

| Min | What | How |
| --- | --- | --- |
| 0–2 | **Scores** | Everyone runs `./gradlew round1` on their own branch and says their points out loud, plus the one part that hurt most. |
| 2–6 | **Predictions** | Go through Q1 and Q2 together. Most points are lost here. Q3 and Q4 take 30 s each. |
| 6–11 | **Code** | Whoever got the most points in a part shows their code for 2b or 2c and `History.undo`. Compare it with the reference in `src/`. |
| 11–15 | **Discussion** | Pick two of the questions at the end. |

---

## Part 1 · Predictions

### Q1 · `B0 B2 1 1`

1. `new B()` gives every field its default value first: `A.x = 0`, `B.x = 0`.
2. `B()` calls `super()`, so `A`'s initializer sets `A.x = 1`, and then `A()` calls `show()`.
3. `show()` is **overridden**, so `B.show()` runs. It reads `B.x`, and `B`'s field initializers haven't run yet → **`B0`**.
4. Back in `B`: `B.x = 2`, then `show()` → **`B2`**.
5. `a.x`: fields are chosen by the **static type** (`A`), and `B.x` only *hides* `A.x` → **`1`**.
6. `a.get()` is defined only in `A` and reads `A.x` → **`1`**.

> Lesson: methods are bound dynamically, fields statically. Don't call overridable methods from a constructor. (09-inheritance, S. 74–77, 84–91)

### Q2 · `QP QP QQ`

| Call | Compiler picks (static types) | Runtime runs (dynamic type `Q`) |
| --- | --- | --- |
| `p.m(q)` | `P` only knows `m(P)` → `m(P)` | `Q`'s override of `m(P)` → `QP` |
| `q.m(p)` | argument is static type `P` → `m(P)` | → `QP` |
| `q.m(q)` | `m(Q)` is more specific → `m(Q)` | → `QQ` |

The common wrong answer is `QQ QP QQ`. That assumes the runtime type of the argument chooses the overload. It doesn't. (12-polymorphism-and-generics, S. 9–12, 22)

### Q3 · `9 1`

`a` is a copy of the reference. `a[0] = 9` changes the caller's array. After `a = new int[]{7}`, the method only changes its own new array. `n` is a copy of the `int`. (05-methods-and-sorting, S. 28–31)

### Q4 · `98cb`

`('a' + 1)` is the `int` 98, and the parentheses are evaluated before `+ ""`. `c += 2` contains a hidden cast `(char)`, so `c` is `'c'`. `(char) ('a' + 1)` is `'b'`. Note that `c = c + 2;` would **not compile**, but `c += 2;` does.

---

## Part 2 · Recursion on lists

The reference solution is in `src/eidip/iglu/IceLists.java`. All three methods follow the same pattern:

```text
empty list → fixed answer
otherwise  → recursive call on l.next, then combine with l.info
```

Common mistakes:

- **Changing the input**, e.g. `l.next = withoutAbove(l.next, limit); return l;`. That is the lecture's *destructive* style (07, S. 102). The task asked for a new list instead, and the test compares the original afterwards.
- **`mergeSorted(null, b)` returning `b` itself.** It returns the right values, but they are old nodes. Return a copy.
- Forgetting a **base case** in `mergeSorted`. You need two: one for `a == null` and one for `b == null`.
- Calling the recursion but **ignoring its return value**.

Cost: every method visits each node once, so it is O(n), with O(n) call-stack depth.

## Part 3 · Undo history

Common mistakes:

- **`Melt.apply` calls `removeBlocks` first and catches the exception.** That works, but it uses an exception for normal control flow. Checking `blocks() >= amount` first is cleaner.
- **Pushing before checking `apply`.** Then failed commands end up on the stack, and `undo` adds blocks that were never removed.
- **Shrinking before decrementing `size`**, or using `<` instead of `<=`. The capacity test then fails at "undo 5" or "undo 7".
- **Not setting `stack[size] = null` after a pop.** No test catches it, but the array then keeps references to objects the program no longer uses.
- A `switch` on `instanceof Build` / `instanceof Melt` inside `History`. It breaks dynamic binding and fails the anonymous-subclass test. `History` only calls `apply` and `undo`.

Why double and shrink at ¼? From an empty stack, *n* pushes and pops copy at most 2*n* values in total, so each operation costs O(1) amortized (08, S. 58–60). Shrinking at ½ would allow thrashing: push, pop, push, pop around the boundary, with a copy every time.

---

## Discussion (pick two)

1. In Q1, what would `((B) a).x` print, and why?
2. Rewrite `countAbove` so it does its work *after* returning from the recursion rather than before. Does it still return the same result?
3. Why is `amount` `protected final` in `Command` and not `public`? What could go wrong otherwise?
4. `History` has no `redo`. Which second data structure would you add, and when must it be cleared?

---

**Kurz-Recap (DE):** Methoden werden dynamisch gebunden, Attribute statisch. Eine im Superkonstruktor aufgerufene überschriebene Methode sieht noch Default-Werte. Der Compiler wählt die Überladung, die Laufzeit die Überschreibung. Rekursion auf Listen: Basisfall `null`, Rekursion auf `next`, Rückgabewert verwenden, Original nicht verändern. Array-Stapel: verdoppeln, wenn voll; halbieren bei ¼ Füllstand, also amortisiert O(1).
