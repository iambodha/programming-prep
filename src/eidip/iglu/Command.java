package eidip.iglu;

/**
 * A change to an igloo that can be undone.
 *
 * <p>This class is given. Do not change it.
 */
public abstract class Command {
    protected final int amount;

    protected Command(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("negative amount");
        }
        this.amount = amount;
    }

    /**
     * Tries to apply this command. Returns {@code true} if the igloo was changed
     * as described. Returns {@code false} if the command cannot be applied; the
     * igloo is then left unchanged.
     */
    public abstract boolean apply(Igloo igloo);

    /** Reverts a previous successful {@link #apply(Igloo)} on the same igloo. */
    public abstract void undo(Igloo igloo);

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + amount + ")";
    }
}
