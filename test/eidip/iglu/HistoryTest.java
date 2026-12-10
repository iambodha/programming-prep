package eidip.iglu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Round 1 · Part 3 · Undo history (22 P.)")
class HistoryTest {
    @Test
    @DisplayName("3a Build applies and undoes (2 P.)")
    void build() {
        Igloo igloo = new Igloo(4);
        Command build = new Build(6);
        assertTrue(build.apply(igloo));
        assertEquals(10, igloo.blocks());
        build.undo(igloo);
        assertEquals(4, igloo.blocks());
    }

    @Test
    @DisplayName("3a Melt only melts what is there (4 P.)")
    void melt() {
        Igloo igloo = new Igloo(5);
        Command melt = new Melt(3);
        assertTrue(melt.apply(igloo));
        assertEquals(2, igloo.blocks());
        assertFalse(melt.apply(igloo), "Only 2 blocks are left, so melting 3 must fail.");
        assertEquals(2, igloo.blocks(), "A failed command must not change the igloo.");
        melt.undo(igloo);
        assertEquals(5, igloo.blocks());
    }

    @Test
    @DisplayName("3b execute pushes only successful commands (4 P.)")
    void execute() {
        Igloo igloo = new Igloo(0);
        History history = new History(igloo);
        assertEquals(0, history.size());
        assertFalse(history.execute(null));
        assertTrue(history.execute(new Build(5)));
        assertFalse(history.execute(new Melt(9)));
        assertEquals(1, history.size());
        assertEquals(5, igloo.blocks());
    }

    @Test
    @DisplayName("3b undo reverts in LIFO order (5 P.)")
    void undoLifo() {
        Igloo igloo = new Igloo(0);
        History history = new History(igloo);
        history.execute(new Build(5));
        history.execute(new Melt(3));
        history.execute(new Build(10));
        assertEquals(12, igloo.blocks());

        assertTrue(history.undo());
        assertEquals(2, igloo.blocks());
        assertTrue(history.undo());
        assertEquals(5, igloo.blocks());
        assertTrue(history.undo());
        assertEquals(0, igloo.blocks());
        assertFalse(history.undo(), "Undo on an empty history returns false.");
        assertEquals(0, history.size());
    }

    @Test
    @DisplayName("3b works with any Command subclass (dynamic binding) (2 P.)")
    void anyCommand() {
        Igloo igloo = new Igloo(1);
        History history = new History(igloo);
        Command doubler = new Command(0) {
            @Override
            public boolean apply(Igloo i) {
                i.addBlocks(i.blocks());
                return true;
            }

            @Override
            public void undo(Igloo i) {
                i.removeBlocks(i.blocks() / 2);
            }
        };
        history.execute(doubler);
        history.execute(doubler);
        assertEquals(4, igloo.blocks());
        history.undo();
        history.undo();
        assertEquals(1, igloo.blocks());
    }

    @Test
    @DisplayName("3b capacity doubles and shrinks like the lecture's array stack (5 P.)")
    void capacity() {
        History history = new History(new Igloo(0));
        assertEquals(2, history.capacity());
        int[] expectedAfterPush = {2, 2, 4, 4, 8, 8, 8, 8, 16};
        for (int i = 0; i < expectedAfterPush.length; i++) {
            history.execute(new Build(1));
            assertEquals(expectedAfterPush[i], history.capacity(), "capacity after push " + (i + 1));
        }
        int[] expectedAfterPop = {16, 16, 16, 16, 8, 8, 4, 4, 4};
        for (int i = 0; i < expectedAfterPop.length; i++) {
            history.undo();
            assertEquals(expectedAfterPop[i], history.capacity(),
                    "capacity after undo " + (i + 1) + " (size " + history.size() + ")");
        }
        assertEquals(0, history.size());
    }
}
