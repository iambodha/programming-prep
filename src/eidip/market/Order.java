package eidip.market;

/** One order line at the fish market: who buys how many pieces of which fish. */
public final class Order {
    private final String customer;
    private final Fish fish;
    private final int pieces;

    public Order(String customer, Fish fish, int pieces) {
        this.customer = customer;
        this.fish = fish;
        this.pieces = pieces;
    }

    public String customer() {
        return customer;
    }

    public Fish fish() {
        return fish;
    }

    public int pieces() {
        return pieces;
    }

    /** 2a · Price of this order in cents. */
    public int totalCents() {
        throw new UnsupportedOperationException("TODO: totalCents");
    }

    /** 2b · Parses a line like {@code "Pingu;SALMON;2"}. Returns null for invalid input. */
    public static Order parse(String line) {
        throw new UnsupportedOperationException("TODO: parse");
    }

    // 2c · TODO: override equals and hashCode.

    @Override
    public String toString() {
        return customer + ";" + fish + ";" + pieces;
    }
}
