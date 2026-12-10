package eidip.iglu;

/**
 * One ice floe (Eisscholle) in a singly linked list, in the style of the
 * {@code List} class from lecture 07: {@code info} is the value, {@code next}
 * the rest of the list, and {@code null} is the empty list.
 *
 * <p>This class is given. Do not change it.
 */
public class Floe {
    public int info;
    public Floe next;

    public Floe(int info, Floe next) {
        this.info = info;
        this.next = next;
    }

    /** Builds a list with the given values in order, e.g. {@code Floe.of(3, 1, 4)}. */
    public static Floe of(int... values) {
        Floe head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new Floe(values[i], head);
        }
        return head;
    }

    /** Returns e.g. {@code "[3, 1, 4]"}; the empty list is {@code "[]"}. */
    public static String toString(Floe l) {
        StringBuilder sb = new StringBuilder("[");
        for (Floe cur = l; cur != null; cur = cur.next) {
            sb.append(cur.info);
            if (cur.next != null) {
                sb.append(", ");
            }
        }
        return sb.append(']').toString();
    }

    @Override
    public String toString() {
        return toString(this);
    }
}
