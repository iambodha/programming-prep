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
        return pieces * fish.centsPerPiece();
    }

    /** 2b · Parses a line like {@code "Pingu;SALMON;2"}. Returns null for invalid input. */
    public static Order parse(String line) {
        if (line == null) {
            return null;
        }
        String[] fields = line.split(";", -1);
        if (fields.length != 3) {
            return null;
        }
        String customer = fields[0].trim();
        if (customer.isEmpty()) {
            return null;
        }
        Fish fish = null;
        for (Fish f : Fish.values()) {
            if (f.name().equalsIgnoreCase(fields[1].trim())) {
                fish = f;
            }
        }
        if (fish == null) {
            return null;
        }
        int pieces;
        try {
            pieces = Integer.parseInt(fields[2].trim());
        } catch (NumberFormatException e) {
            return null;
        }
        if (pieces < 1 || pieces > 99) {
            return null;
        }
        return new Order(customer, fish, pieces);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Order o)) {
            return false;
        }
        return customer.equals(o.customer) && fish == o.fish && pieces == o.pieces;
    }

    @Override
    public int hashCode() {
        return 31 * (31 * customer.hashCode() + fish.hashCode()) + pieces;
    }

    @Override
    public String toString() {
        return customer + ";" + fish + ";" + pieces;
    }
}
