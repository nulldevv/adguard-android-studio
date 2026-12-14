package L0;

/** MobileLicenseType.kt */
public enum d {
    Standard("STANDARD"),
    Premium("PREMIUM"),
    Mobile("MOBILE"),
    Beta("BETA"),
    Bonus("BONUS"),
    Personal("PERSONAL"),
    Family("FAMILY");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L0.d$a Companion = new L0.d$a(null);
    private final String wire;

    d(String wire) {
        this.wire = wire;
    }

    public static m7.a getEntries() {
        return L0.d.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
