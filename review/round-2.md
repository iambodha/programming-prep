# Review 2 · Fischmarkt (15 min)

| Min | What | How |
| --- | --- | --- |
| 0–2 | **Scores** | `./gradlew round2`, then everyone says their points and the part that hurt most. |
| 2–5 | **Predictions** | Q1 and Q2 in detail, Q3 and Q4 quickly. |
| 5–11 | **Code** | `Order.parse` (which rule did people forget?), `equals`/`hashCode`, and `Market.ranking`. |
| 11–15 | **Wrap-up** | Each person names **one** topic from both rounds to repeat this week. |

---

## Part 1 · Predictions

### Q1 · `true false true`

- `x.equals(42)`: the `42` is boxed to `Integer`, so the values and types are equal → `true`.
- `x.equals(y)`: `y` is a `Long`. `Integer.equals` also requires the same wrapper type → `false`. (13-enumerations-and-wrappers, S. 53)
- `x == 42`: one side is primitive, so `x` is **unboxed** and two `int`s are compared → `true`.

Remember: `==` between two **references** (`Integer == Integer`) checks identity (S. 52). As soon as one side is primitive, the values are compared.

### Q2 · `error 2`

`limit` is reassigned in line 3, so it is not *effectively final*. The compiler rejects the lambda in **line 2**, where `limit` is captured. (11-anonymous-classes-and-functional-interfaces, S. 22)

### Q3 · `true false [a, b]`

`Set.add` returns a `boolean`: `true` if the set changed. Adding `"b"` a second time → `false`. A `TreeSet` prints in sorted order. (15-collections, S. 7, 35)

### Q4 · `ice iceberg ice!`

`toUpperCase()` returns a **new** string, which is thrown away here, and `s` stays `"ice"`. `StringBuilder.append` changes the builder itself. (14-strings-and-hashing, S. 4–5)

---

## Part 2 · `Order`

Which `parse` rule did people miss? Usually one of these:

| Missed rule | Symptom |
| --- | --- |
| `split(";")` without `-1` | `"Pingu;SALMON;2;"` is accepted, because the trailing empty field was dropped |
| `Fish.valueOf(...)` without `try/catch` | `"Pingu;SHARK;2"` throws an `IllegalArgumentException` |
| `parseInt` without `try/catch` | `"2x"` and `"99999999999"` throw a `NumberFormatException` |
| Trimming after checking for empty | `"   ;SALMON;2"` is accepted |
| Fish compared case-sensitively | `"salmon"` is rejected |

**`equals`/`hashCode`.** `customer == o.customer` fails the test, because the test builds the name with `new String("Pingu")`. Comparing `fish` with `==` is fine, because each enum constant exists exactly once. The contract is: *equal objects must have equal hash codes* (14, S. 69). If you override `equals` but not `hashCode`, `HashSet` looks in the wrong bucket, and `Market.add` stops detecting duplicates.

## Part 3 · `sumBy`

- `result.put(k, result.get(k) + a)` throws a `NullPointerException` for a new key, because `null` can't be unboxed. Use `getOrDefault(k, 0)` or check with `containsKey`.
- The wildcards: `Function<? super T, …>` lets you pass a function that accepts a *more general* type, for example a `Function<Object, String>` for `T = Order`. `? extends K` lets it return a *more specific* type. (12-polymorphism-and-generics, S. 62, 70)

## Part 4 · `Market`

- **`HashSet<Order>` + `Set.add`** makes duplicate detection one line. A `List` with `contains` works too, but costs O(n) per `add`.
- **`TreeMap`** gives alphabetical key order for free. A `HashMap` has *no* guaranteed order (15, S. 37), and the alphabetical-order test catches that.
- **Ranking with a tie-break.** `Integer.compare(rev.get(b), rev.get(a))` sorts from high to low. When revenues are equal, `a.compareTo(b)` puts the names in alphabetical order. An equivalent library version is `Comparator.<String, Integer>comparing(rev::get).reversed().thenComparing(Comparator.naturalOrder())`, which is outside the lecture material and not required.
- **Defensive copies.** `select` and `revenueByCustomer` return new collections, so a caller can't change the market's internal state (information hiding, 08).

---

## Wrap-up: what to repeat

| You lost points in… | Repeat |
| --- | --- |
| R1 Q1/Q2, R2 Q1 | 09 S. 74–91 and 12 S. 9–22: draw static vs. dynamic type for every call |
| R1 Part 2 | 07 lists + 06 recursion: write `copy`, `reverse` and `insertSorted` recursively |
| R1 Part 3 | 08 array stack and ring buffer: implement the ring-buffer queue from memory |
| R2 Part 2 | 13 S. 58 + 14 S. 15, 69: write `parse` for a different line format, then `equals`/`hashCode` for two classes |
| R2 Part 3–4 | 12 S. 50–70 + 15: redo `ranking` with three sort keys |

---

**Kurz-Recap (DE):** `Integer.equals` vergleicht Wert *und* Typ, `==` zwischen Referenzen die Identität. Lambdas erfassen nur effectively final Variablen. `Set.add` liefert einen `boolean`. Strings sind unveränderlich, `StringBuilder` nicht. `split` verwirft leere Felder am Ende, außer mit Limit `-1`. Wer `equals` überschreibt, muss auch `hashCode` überschreiben. `TreeMap` sortiert Schlüssel, `HashMap` nicht. Sortieren mit Tie-Break: erst Umsatz absteigend, dann Name aufsteigend.
