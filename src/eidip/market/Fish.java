package eidip.market;

/**
 * The fish sold at the Pingu fish market, with the price of one piece in cents.
 *
 * <p>This enum is given. Do not change it.
 */
public enum Fish {
    HERRING(120),
    COD(250),
    TUNA(380),
    SALMON(450);

    private final int centsPerPiece;

    Fish(int centsPerPiece) {
        this.centsPerPiece = centsPerPiece;
    }

    public int centsPerPiece() {
        return centsPerPiece;
    }
}
