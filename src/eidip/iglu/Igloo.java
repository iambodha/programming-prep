package eidip.iglu;

/**
 * An igloo that consists of a number of ice blocks.
 *
 * <p>This class is given. Do not change it.
 */
public class Igloo {
    private int blocks;

    public Igloo(int blocks) {
        if (blocks < 0) {
            throw new IllegalArgumentException("negative block count");
        }
        this.blocks = blocks;
    }

    public int blocks() {
        return blocks;
    }

    public void addBlocks(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative amount");
        }
        blocks += n;
    }

    /** @throws IllegalStateException if the igloo has fewer than {@code n} blocks */
    public void removeBlocks(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative amount");
        }
        if (n > blocks) {
            throw new IllegalStateException("only " + blocks + " blocks left");
        }
        blocks -= n;
    }
}
