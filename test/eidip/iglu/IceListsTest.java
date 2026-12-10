package eidip.iglu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import eidip.AnswerCheck;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 1 · Part 2 · Recursion on lists (15 P.)")
class IceListsTest {
    @BeforeEach
    void recursionOnly() {
        AnswerCheck.assertNoLoops("src/eidip/iglu/IceLists.java");
    }

    private static Set<Floe> nodes(Floe... lists) {
        Set<Floe> result = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Floe l : lists) {
            for (Floe cur = l; cur != null; cur = cur.next) {
                result.add(cur);
            }
        }
        return result;
    }

    private static void assertNoSharedNodes(Floe result, Floe... inputs) {
        Set<Floe> old = nodes(inputs);
        for (Floe cur = result; cur != null; cur = cur.next) {
            assertFalse(old.contains(cur), "The result must consist of new nodes only.");
        }
    }

    @Test
    @DisplayName("2a countAbove (3 P.)")
    void countAbove() {
        assertEquals(0, IceLists.countAbove(null, 0));
        assertEquals(3, IceLists.countAbove(Floe.of(3, 1, 4, 1, 5), 2));
        assertEquals(0, IceLists.countAbove(Floe.of(3, 1, 4, 1, 5), 5));
        assertEquals(2, IceLists.countAbove(Floe.of(-7, -2, 0), -5));
    }

    @Test
    @DisplayName("2b withoutAbove keeps order and builds a new list (6 P.)")
    void withoutAbove() {
        Floe original = Floe.of(3, 1, 4, 1, 5);
        Floe result = IceLists.withoutAbove(original, 3);
        assertEquals("[3, 1, 1]", Floe.toString(result));
        assertEquals("[3, 1, 4, 1, 5]", Floe.toString(original), "The original list must not change.");
        assertNoSharedNodes(result, original);

        assertNull(IceLists.withoutAbove(null, 3));
        assertNull(IceLists.withoutAbove(Floe.of(8, 9), 3));

        Floe all = Floe.of(1, 2);
        Floe copy = IceLists.withoutAbove(all, 10);
        assertEquals("[1, 2]", Floe.toString(copy));
        assertNoSharedNodes(copy, all);
    }

    @Test
    @DisplayName("2c mergeSorted (6 P.)")
    void mergeSorted() {
        Floe a = Floe.of(1, 4, 7);
        Floe b = Floe.of(2, 3, 8, 9);
        Floe merged = IceLists.mergeSorted(a, b);
        assertEquals("[1, 2, 3, 4, 7, 8, 9]", Floe.toString(merged));
        assertEquals("[1, 4, 7]", Floe.toString(a), "Input lists must not change.");
        assertEquals("[2, 3, 8, 9]", Floe.toString(b), "Input lists must not change.");
        assertNoSharedNodes(merged, a, b);

        assertEquals("[1, 2, 2, 2, 3]", Floe.toString(IceLists.mergeSorted(Floe.of(1, 2, 2), Floe.of(2, 3))));
        assertNull(IceLists.mergeSorted(null, null));

        Floe only = Floe.of(5, 6);
        Floe copy = IceLists.mergeSorted(null, only);
        assertEquals("[5, 6]", Floe.toString(copy));
        assertNoSharedNodes(copy, only);
        assertNoSharedNodes(IceLists.mergeSorted(only, null), only);
    }
}
