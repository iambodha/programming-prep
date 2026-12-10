package eidip;

import eidip.iglu.Floe;
import eidip.iglu.IceLists;
import eidip.market.Order;

/**
 * A place to try your code by hand. Click the green arrow next to {@code main}.
 * Your points come from the tests: run "Round 1" or "Round 2" instead.
 * A method you haven't written yet throws {@code UnsupportedOperationException: TODO}.
 */
public class Playground {
    public static void main(String[] args) {
        Floe floes = Floe.of(3, 1, 4, 1, 5);
        System.out.println("withoutAbove: " + IceLists.withoutAbove(floes, 3));
        System.out.println("parse:        " + Order.parse("Pingu;SALMON;2"));
    }
}
