package eidip.iglu;

/** Part 3a · Removes {@code amount} blocks, but only if the igloo has enough of them. */
public class Melt extends Command {
    public Melt(int amount) {
        super(amount);
    }

    @Override
    public boolean apply(Igloo igloo) {
        if (igloo.blocks() < amount) {
            return false;
        }
        igloo.removeBlocks(amount);
        return true;
    }

    @Override
    public void undo(Igloo igloo) {
        igloo.addBlocks(amount);
    }
}
