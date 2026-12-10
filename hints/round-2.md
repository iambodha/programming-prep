# Hints · Round 2

Open one level at a time. Each level gives away a bit more than the one before.

## Part 1 · Predictions

<details><summary>Q1 · Level 1</summary>

`x.equals(...)` receives an `Object`, so the `int` argument is **boxed** first. Into what type? `Integer.equals` also compares the wrapper **type**. In `x == 42`, one side is a primitive.

</details>

<details><summary>Q2 · Level 1</summary>

Which local variables may a lambda use? Is `limit` reassigned anywhere?

</details>

<details><summary>Q3 · Level 1</summary>

What does `Set.add` return: the set, or something else? And in which order does a `TreeSet` print its elements?

</details>

<details><summary>Q4 · Level 1</summary>

Does `s.toUpperCase()` change `s`? What happens to its result? Compare that with `sb.append`.

</details>

## Part 2 · Order

<details><summary>2b · Level 1 · Structure</summary>

Check the rules one after another and `return null;` as soon as one fails:

1. `null` check
2. split, then check the field count
3. trim the fields, then check the customer
4. look up the fish
5. parse the number and check its range

</details>

<details><summary>2b · Level 2 · The trailing semicolon</summary>

`"Pingu;SALMON;2;".split(";")` has length **3**, because the trailing empty string is dropped. With `split(";", -1)` it has length 4. Read the API excerpt again.

</details>

<details><summary>2b · Level 2 · Exceptions</summary>

`Integer.parseInt` and `Fish.valueOf` both throw on bad input. You can wrap each one in `try { ... } catch (NumberFormatException e) { return null; }`. For the fish, you can also avoid the exception by looping over `Fish.values()` and comparing `f.name()` with `equalsIgnoreCase`.

</details>

<details><summary>2c · Level 1</summary>

```java
@Override
public boolean equals(Object other) {
    if (!(other instanceof Order o)) return false;   // also handles null
    return ...;
}
```

Compare `customer` with `equals`, not `==`. The tests build the name with `new String("Pingu")`. `fish` is an enum constant and `pieces` is an `int`. `hashCode` must use the same fields. `java.util.Objects.hash(...)` is allowed.

</details>

## Part 3 · sumBy

<details><summary>Level 1</summary>

Create a `Map<K, Integer> result = new HashMap<>();`, loop over `items` with an enhanced for loop, and compute `K k = key.apply(item);` and `int a = amount.apply(item);`.

</details>

<details><summary>Level 2</summary>

To add to the stored value, use `result.put(k, result.getOrDefault(k, 0) + a);`. Watch out: `result.get(k) + a` throws a `NullPointerException` the first time, because unboxing `null` fails.

</details>

## Part 4 · Market

<details><summary>Level 1 · Which collection?</summary>

To reject duplicates, use `Set<Order> orders = new HashSet<>();`. `add` is then a single line, because `Set.add` already returns `true` or `false`. This only works if `Order` has a correct `equals`/`hashCode`.

</details>

<details><summary>Level 2 · revenueByCustomer</summary>

A `TreeMap` keeps its keys sorted. `new TreeMap<>(someMap)` copies any map into a sorted one. With Part 3 this is a single line: `Stats.sumBy(orders, o -> o.customer(), o -> o.totalCents())`.

</details>

<details><summary>Level 2 · ranking</summary>

Get the revenue map, copy its keys into an `ArrayList`, and sort with a comparator lambda:

```java
names.sort((a, b) -> {
    int byRevenue = Integer.compare(rev.get(b), rev.get(a));   // b before a → high to low
    return byRevenue != 0 ? byRevenue : a.compareTo(b);
});
```

</details>
