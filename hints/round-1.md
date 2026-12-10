# Hints · Round 1

Open one level at a time. Each level gives away a bit more than the one before.

## Part 1 · Predictions

<details><summary>Q1 · Level 1</summary>

Go through object creation step by step. All fields start with default values (0, null). Then the superclass part is built, then this class's field initializers run, and only then does the rest of the constructor body run. Which `show()` runs during `A()`?

</details>

<details><summary>Q1 · Level 2</summary>

Fields are **not** overridden. `B` has its own second field `x`. `a.x` is chosen by the **static** type of `a`, while `a.get()` runs the method from `A`, which reads `A`'s `x`.

</details>

<details><summary>Q2 · Level 1</summary>

Two phases. The **compiler** picks the signature, using only the static types of the receiver and the argument. At **runtime**, the receiver's dynamic class decides which body runs.

</details>

<details><summary>Q2 · Level 2</summary>

Through a variable of type `P`, the compiler only knows `m(P)`. `m(Q)` is an overload, not an override, so it is invisible through `p`.

</details>

<details><summary>Q3 · Level 1</summary>

The method receives a **copy** of the reference and a copy of the `int`. Which assignments change something the caller can still see?

</details>

<details><summary>Q4 · Level 1</summary>

`'a' + 1` is an `int` expression. `c += 2` includes a hidden cast back to `char`. String concatenation runs from left to right, and `('a' + 1)` is evaluated **before** `+ ""`.

</details>

## Part 2 · Recursion on lists

<details><summary>Level 1 · The pattern</summary>

Every method has the same shape:

```java
if (l == null) return /* answer for the empty list */;
/* recursive call on l.next */
/* combine the result with l.info */
```

Ask yourself what the answer is for the empty list, and how you get the answer for `l` once you know the answer for `l.next`.

</details>

<details><summary>Level 2 · withoutAbove</summary>

Get the filtered rest first: `Floe rest = withoutAbove(l.next, limit);`. If `l.info` should stay, put a **new** node in front: `new Floe(l.info, rest)`. Otherwise just return `rest`. Don't assign to `l.next`.

</details>

<details><summary>Level 2 · mergeSorted</summary>

There are two base cases: if one list is empty, return a **copy** of the other. A copy is easy with `withoutAbove(x, Integer.MAX_VALUE)` or a small private `copy` helper. Otherwise compare the two heads, create a new node with the smaller value, and recurse on the list it came from.

</details>

## Part 3 · Undo history

<details><summary>3a · Level 1</summary>

`amount` is a `protected` field in `Command`, so the subclasses can read it directly. In `Melt.apply`, check `igloo.blocks() >= amount` **before** calling `removeBlocks`.

</details>

<details><summary>3b · Level 1 · Fields</summary>

You need three fields: the igloo, a `Command[]` array and an `int size`. The next free slot is `stack[size]`.

</details>

<details><summary>3b · Level 2 · resize</summary>

Write one private helper for both directions:

```java
private void resize(int newCapacity) {
    Command[] bigger = new Command[newCapacity];
    // copy the first size entries
    stack = bigger;
}
```

Grow before you store into a full array. Shrink after you have decreased `size`.

</details>

<details><summary>3b · Level 2 · undo</summary>

Decrease `size`, take `stack[size]`, set that slot to `null` (so the stack no longer keeps the object alive), call `undo(igloo)` on the command, then check the shrink rule.

</details>
