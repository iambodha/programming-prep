package eidip.iglu;

/** Part 3a · Adds {@code amount} blocks to the igloo. */
public class Build extends Command {
    public Build(int amount) {
        super(amount);
    }

    @Override
    public boolean apply(Igloo igloo) {
        throw new UnsupportedOperationException("TODO: Build.apply");
    }

    @Override
    public void undo(Igloo igloo) {
        throw new UnsupportedOperationException("TODO: Build.undo");
    }
}
