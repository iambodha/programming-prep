# EiDiP Group Mock Exam · Iglu & Fischmarkt

A two-hour practice session for **Einführung in die Informatik und Programmierung (EiDiP, TUM)**, lectures 04–15. There are two 45-minute rounds, and each one is followed by a 15-minute group review.

The tasks are kept short and cover many concepts. Each part tests a different idea from the lectures, such as constructor order, recursion on lists, the array stack, `equals`/`hashCode`, generics with lambdas, and `TreeMap`. Nobody has to write long code. Every part has public tests, so you can see your points while you work.

> These tasks are **new practice material written for this session**. They are not official TUM exam questions. The lecture references below point to the official slides. Check them there.

---

## Session plan (2 h)

| Time | Block | What happens |
| --- | --- | --- |
| 0:00 – 0:45 | **Round 1 · Iglu** | [tasks/round-1.md](tasks/round-1.md) · inheritance, call by value, recursion on lists, abstract classes, array stack |
| 0:45 – 1:00 | **Review 1** | Compare scores, walk through the traps, discuss ([review guide](#solutions-and-review)) |
| 1:00 – 1:45 | **Round 2 · Fischmarkt** | [tasks/round-2.md](tasks/round-2.md) · wrappers, lambdas, strings, enums, `equals`/`hashCode`, generics, collections |
| 1:45 – 2:00 | **Review 2** | Same format, then pick what each person should repeat |

Both rounds are worth **45 points**, about one point per minute. Getting 30 or more points in a round is a good result. Don't expect a full score.

## Before the session (5 min, at home)

You need **JDK 25** and any IDE. IntelliJ IDEA works well.

```bash
git clone <this-repo-url>
cd eidip-group-mock-exam
./gradlew round1        # Windows: gradlew.bat round1
```

The first run downloads Gradle and JUnit (and JDK 25, if you don't have it). You should see `BUILD SUCCESSFUL` and many `FAILED` lines. That is correct, because nothing is solved yet. If you get past this point, your setup is fine.

### IntelliJ IDEA

1. **File → Open**, select the repo folder (or its `build.gradle`) and choose **Open as Project**. Trust the project and wait until the Gradle sync finishes.
2. The run menu at the top right now has **Round 1** and **Round 2**. Press the green ▶ to run the tests. Each test shows up with its points.
3. The task classes such as `Igloo` or `IceLists` have no `main` method, so there is nothing to run in them directly. To try your code by hand, open `src/eidip/Playground.java` and click the ▶ next to `main`.

If IntelliJ shows red package names or "Could not find or load main class", the project was opened as a plain folder. Close it, delete the `.idea` folder, and open it again as a Gradle project. If it complains about the JDK, set **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JVM** to a JDK 17 or newer.

## During a round

1. Open the task sheet ([round 1](tasks/round-1.md), [round 2](tasks/round-2.md)) and fill in the `TODO`s under `src/`.
2. Check your progress at any time:

   ```bash
   ./gradlew round1     # or: ./gradlew round2
   ```

   Every test name shows its points, e.g. `2b withoutAbove keeps order and builds a new list (6 P.) PASSED`. Add up the points of the tests that pass to get your score. A test with several sub-cases (such as `2b parse rejects invalid lines`) only counts once all of its cases pass.
3. **Prediction questions:** solve them on paper and write the exact output into `Predictions.java`. Don't run the snippets. The tests only tell you whether your answer is right. They never show the answer.

### Rules for a realistic run

- Work **alone** during the 45 minutes. Discuss everything in the review afterwards.
- Allowed: the lecture slides and the official Java API documentation.
- Not allowed: AI assistants, searching the web for solutions, the `solutions` branch.
- Stuck for more than 5 minutes? Open the hints ([round 1](hints/round-1.md), [round 2](hints/round-2.md)). Each one is folded and comes in levels. Open only one level at a time and note which hints you used. There is no penalty. The notes just show what to repeat later.
- Keep the public signatures. You may add private fields and helper methods.

## Solutions and review

The solutions and the review guides are on the **`solutions` branch**. Only open them in the review block:

```bash
git fetch origin solutions
git switch solutions        # back to your own work: git switch main
```

On GitHub, use the branch dropdown and choose `solutions`. You'll find:

- `review/round-1.md` and `review/round-2.md`: a 15-minute agenda, the prediction answers with explanations, common mistakes and discussion questions
- `src/`: one complete reference solution that passes all tests

Commit or stash your own work before switching branches, e.g. `git stash`, then `git switch solutions`, and `git switch main && git stash pop` afterwards.

## What each part practises

| Round | Part | Concept (German term) | Lecture slides |
| --- | --- | --- | --- |
| 1 | 1 Q1 | Constructor order, field hiding (Verdecken von Attributen) | 09-inheritance, S. 74–77, 84–91 |
| 1 | 1 Q2 | Overloading vs. overriding, static vs. dynamic type | 12-polymorphism-and-generics, S. 9–12, 22 |
| 1 | 1 Q3 | Call by value, copied array reference | 05-methods-and-sorting, S. 28–31 |
| 1 | 1 Q4 | `char` arithmetic, compound assignment | 04-more-java |
| 1 | 2 | Recursion on linked lists, merge (Mischen) | 06-recursion; 07-classes-and-lists, S. 102 |
| 1 | 3 | Abstract classes, dynamic binding, array stack with `resize` | 10-abstract-classes-and-interfaces; 08-abstract-data-types, S. 40–41, 57–60 |
| 2 | 1 Q1 | Wrapper `equals` vs. `==` | 13-enumerations-and-wrappers, S. 52–53 |
| 2 | 1 Q2 | Lambdas capture only effectively final variables | 11-anonymous-classes-and-functional-interfaces, S. 22 |
| 2 | 1 Q3 | `Set.add` return value, `TreeSet` order | 15-collections, S. 7, 35 |
| 2 | 1 Q4 | Immutable `String` vs. `StringBuilder` | 14-strings-and-hashing, S. 4–5 |
| 2 | 2 | String parsing, `enum`, `parseInt` + `NumberFormatException`, `equals`/`hashCode` contract | 13, S. 58; 14, S. 15, 69 |
| 2 | 3 | Generic methods, `Function<T,R>`, wildcards | 12-polymorphism-and-generics, S. 50, 62, 70 |
| 2 | 4 | `HashSet`, `TreeMap`, sorting with a tie-break, `Predicate` | 15-collections, S. 6–7, 37; 12, S. 59–60 |

"S." means the physical page in the lecture PDF.

## Repository layout

```
tasks/           task sheets for both rounds (start here)
hints/           folded hints, in levels
src/eidip/iglu/      Round 1 code: Predictions, IceLists, Build, Melt, History (+ given Floe, Igloo, Command)
src/eidip/market/    Round 2 code: Predictions, Order, Stats, Market (+ given Fish)
test/            public JUnit tests, which show the points per test
```

Doing this alone? Use the same plan: set a 45-minute timer, then read the review guide on the `solutions` branch.
