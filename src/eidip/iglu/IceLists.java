package eidip.iglu;

/**
 * Part 2 · Recursion on linked lists.
 *
 * <p>Solve every method recursively. Loops ({@code for}, {@code while}) are not
 * allowed in this file. You may add private recursive helper methods.
 */
public final class IceLists {
    private IceLists() {
    }

    /** 2a · Number of floes whose {@code info} is strictly greater than {@code limit}. */
    public static int countAbove(Floe l, int limit) {
        if (l == null) {
            return 0;
        }
        return (l.info > limit ? 1 : 0) + countAbove(l.next, limit);
    }

    /**
     * 2b · A new list with all floes whose {@code info <= limit}, in their original
     * order. The original list must stay unchanged and the result consists of new
     * nodes only.
     */
    public static Floe withoutAbove(Floe l, int limit) {
        if (l == null) {
            return null;
        }
        Floe rest = withoutAbove(l.next, limit);
        return l.info <= limit ? new Floe(l.info, rest) : rest;
    }

    /**
     * 2c · Merges two ascending lists into a new ascending list. Neither input list
     * may be changed and the result consists of new nodes only.
     */
    public static Floe mergeSorted(Floe a, Floe b) {
        if (a == null) {
            return copy(b);
        }
        if (b == null) {
            return copy(a);
        }
        if (a.info <= b.info) {
            return new Floe(a.info, mergeSorted(a.next, b));
        }
        return new Floe(b.info, mergeSorted(a, b.next));
    }

    private static Floe copy(Floe l) {
        return l == null ? null : new Floe(l.info, copy(l.next));
    }
}
