package eidip.iglu;

/**
 * Part 3b · An undo history for one igloo, implemented as an array stack
 * (Stapel, LIFO). Do not use classes from java.util.
 */
public class History {
    public History(Igloo igloo) {
        // TODO: store the igloo, create an empty stack with capacity 2.
    }

    public boolean execute(Command command) {
        throw new UnsupportedOperationException("TODO: execute");
    }

    public boolean undo() {
        throw new UnsupportedOperationException("TODO: undo");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO: size");
    }

    public int capacity() {
        throw new UnsupportedOperationException("TODO: capacity");
    }
}
