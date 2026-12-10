package eidip.iglu;

/** Part 3a · Removes {@code amount} blocks, but only if the igloo has enough of them. */
public class Melt extends Command {
    public Melt(int amount) {
        super(amount);
    }

    @Override
    public boolean apply(Igloo igloo) {
        throw new UnsupportedOperationException("TODO: Melt.apply");
    }

    @Override
    public void undo(Igloo igloo) {
        throw new UnsupportedOperationException("TODO: Melt.undo");
    }
}
