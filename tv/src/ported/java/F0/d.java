package F0;

/** MobileLicenseType.kt */
public enum d {
    Standard("STANDARD"),
    Premium("PREMIUM"),
    Mobile("MOBILE"),
    Beta("BETA"),
    Bonus("BONUS"),
    Personal("PERSONAL"),
    Family("FAMILY");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final F0.d$a Companion = new F0.d$a(null);
    private final String wire;

    d(String wire) {
        this.wire = wire;
    }

    public static u6.a getEntries() {
        return F0.d.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
