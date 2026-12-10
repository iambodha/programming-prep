package eidip.iglu;

/** Part 3a · Adds {@code amount} blocks to the igloo. */
public class Build extends Command {
    public Build(int amount) {
        super(amount);
    }

    @Override
    public boolean apply(Igloo igloo) {
        igloo.addBlocks(amount);
        return true;
    }

    @Override
    public void undo(Igloo igloo) {
        igloo.removeBlocks(amount);
    }
}
