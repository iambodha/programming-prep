package eidip.iglu;

/**
 * Part 3b · An undo history for one igloo, implemented as an array stack
 * (Stapel, LIFO). Do not use classes from java.util.
 */
public class History {
    private final Igloo igloo;
    private Command[] stack;
    private int size;

    public History(Igloo igloo) {
        this.igloo = igloo;
        this.stack = new Command[2];
    }

    public boolean execute(Command command) {
        if (command == null || !command.apply(igloo)) {
            return false;
        }
        if (size == stack.length) {
            resize(2 * stack.length);
        }
        stack[size++] = command;
        return true;
    }

    public boolean undo() {
        if (size == 0) {
            return false;
        }
        Command top = stack[--size];
        stack[size] = null;
        top.undo(igloo);
        if (stack.length > 4 && size <= stack.length / 4) {
            resize(stack.length / 2);
        }
        return true;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return stack.length;
    }

    private void resize(int capacity) {
        Command[] b = new Command[capacity];
        for (int i = 0; i < size; i++) {
            b[i] = stack[i];
        }
        stack = b;
    }
}
