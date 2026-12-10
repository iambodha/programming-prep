# Round 2 · Fischmarkt

**45 points · 45 minutes** · code in `src/eidip/market/` · check with `./gradlew round2`

| Part | Topic | Points | Suggested time |
| --- | --- | --- | --- |
| 1 | Predict the output | 8 | 7 min |
| 2 | `Order`: parsing, `equals` and `hashCode` | 15 | 14 min |
| 3 | `Stats.sumBy`: a generic method | 7 | 8 min |
| 4 | `Market`: collections | 15 | 16 min |

Parts 2–4 build on each other only a little. `Market` needs a working `equals`/`hashCode` from 2c, and it's easiest with `Stats.sumBy` from Part 3. You can still start with any part.

The enum `Fish` is given. Each constant has a price per piece in cents:

```java
public enum Fish { HERRING(120), COD(250), TUNA(380), SALMON(450); ... public int centsPerPiece() }
```

---

## Part 1 · Predict the output (8 P.)

Write the exact output into `Predictions.java`, using single spaces. Upper and lower case don't matter. If a snippet **does not compile**, write `error N`, where `N` is the line number the compiler rejects. **Don't run the snippets.**

### Q1 · Wrappers (2 P.)

```java
Integer x = 42;
Long y = 42L;
System.out.print(x.equals(42) + " " + x.equals(y) + " " + (x == 42));
```

### Q2 · Lambdas (2 P.)

```java
/* 1 */ int limit = 2;
/* 2 */ Predicate<String> longWord = w -> w.length() > limit;
/* 3 */ limit = 3;
/* 4 */ System.out.print(longWord.test("abc"));
```

### Q3 · Sets (2 P.)

```java
Set<String> s = new TreeSet<>();
System.out.print(s.add("b"));
s.add("a");
System.out.print(" " + s.add("b") + " ");
System.out.print(s);
```

### Q4 · Strings (2 P.)

```java
String s = "ice";
s.toUpperCase();
String t = s + "berg";
StringBuilder sb = new StringBuilder(s);
sb.append("!");
System.out.print(s + " " + t + " " + sb);
```

---

## Part 2 · `Order` (15 P.)

An `Order` stores a `customer` (String), a `fish` (Fish) and a number of `pieces` (int). The constructor, the getters and `toString` are given.

**2a · `int totalCents()` (1 P.)**
Price of the order: `pieces` × price per piece of the fish.

**2b · `static Order parse(String line)` (9 P.)**
The market writes orders as text lines in the form `customer;FISH;pieces`. Return the matching `Order`, or **`null`** if the line is invalid. `parse` must **never throw** an exception.

A line is valid exactly when **all** of these hold:

1. The line is not `null` and splits at `;` into **exactly three** fields. Empty fields count too, so `"Pingu;SALMON;2;"` has four fields.
2. Each field is trimmed with `trim()` before it is checked.
3. The customer is not empty after trimming.
4. The fish is the name of a `Fish` constant, **ignoring upper and lower case** (`salmon`, `Salmon` and `SALMON` are all fine).
5. The number of pieces is an integer from **1 to 99**.

| Line | Result |
| --- | --- |
| `"Pingu;SALMON;2"` | `Order("Pingu", SALMON, 2)` |
| `"  Pingu Jr ; salmon ;  12 "` | `Order("Pingu Jr", SALMON, 12)` |
| `"Pingu;SALMON"` | `null`: only two fields |
| `"Pingu;SALMON;2;"` | `null`: four fields, the last one empty |
| `"   ;SALMON;2"` | `null`: empty customer |
| `"Pingu;SHARK;2"` | `null`: no such fish |
| `"Pingu;SALMON;2x"` | `null`: not a number |
| `"Pingu;SALMON;100"` | `null`: more than 99 |

> **API excerpt**
> - `String[] split(String regex)` splits around matches of `regex`. *Trailing empty strings are not included in the resulting array.*
> - `String[] split(String regex, int limit)`: with a **negative** `limit`, the pattern is applied as often as possible and trailing empty strings are **kept**.
> - `static int Integer.parseInt(String s)` throws a `NumberFormatException` if `s` is not a valid `int`.
> - `static Fish Fish.valueOf(String name)` throws an `IllegalArgumentException` if no constant has exactly this name. `Fish.values()` returns all constants.
> - `String toUpperCase()`, `String trim()`, `boolean isEmpty()`

**2c · `equals` and `hashCode` (5 P.)**
Two orders are equal when their customer (by content), fish and pieces are equal. Override `equals(Object)` and `hashCode()` so that `HashSet<Order>` and `HashMap` work correctly. `equals` must handle `null` and objects of other classes.

---

## Part 3 · `Stats.sumBy` (7 P.)

Implement the generic method in `Stats.java`:

```java
public static <T, K> Map<K, Integer> sumBy(Iterable<T> items,
                                          Function<? super T, ? extends K> key,
                                          Function<? super T, Integer> amount)
```

Group the items by `key.apply(item)` and add up `amount.apply(item)` within each group. Return a **new** map from every key that occurs to its sum. For no items, return an empty map.

```java
sumBy(List.of("ice", "a", "sea", "b", "floe"), w -> w.length(), w -> 1)
    → {1=2, 3=2, 4=1}     // how many words of each length

sumBy(orders, o -> o.fish(), o -> o.pieces())
    → pieces sold per fish
```

---

## Part 4 · `Market` (15 P.)

`Market` is the order book. Pick suitable collections from `java.util` and declare your fields with **interface types** (`Set<…>`, `Map<…>`, `List<…>`).

- **`boolean add(Order order)` (3 P., together with `size`)**: `null` returns `false`. An order **equal** to one that is already stored is a duplicate and returns `false`. Otherwise store it and return `true`.
- **`int size()`**: number of stored orders.
- **`Map<String, Integer> revenueByCustomer()` (5 P.)**: a **new** map from each customer to the total of their orders in cents. Iterating over its keys must give the customers in **alphabetical order** (natural `String` order). Changing the returned map must not affect the market.
- **`List<String> ranking()` (5 P.)**: all customers, sorted by revenue **from high to low**. Customers with equal revenue come in **alphabetical order**.
- **`List<Order> select(Predicate<? super Order> condition)` (2 P.)**: a new list with all stored orders that satisfy `condition`, in any order.

### Example

```text
add("Rocky", TUNA, 2)       760 ct
add("Alba", SALMON, 1)      450 ct
add("Pingu", HERRING, 5)    600 ct
add("Alba", HERRING, 1)     120 ct
add("Bodo", COD, 3)         750 ct
add("Pingu", HERRING, 1)    120 ct
add("Zed", COD, 3)          750 ct
add("Zed", COD, 3)          → false (duplicate)

revenueByCustomer()  → {Alba=570, Bodo=750, Pingu=720, Rocky=760, Zed=750}
ranking()            → [Rocky, Bodo, Zed, Pingu, Alba]
select(o -> o.pieces() >= 3)  → Pingu;HERRING;5, Bodo;COD;3, Zed;COD;3 (any order)
```

---

<sub>New practice material for a study group, not an official TUM exam. Concepts follow the EiDiP lectures 11–15. See the topic table in the [README](../README.md).</sub>
