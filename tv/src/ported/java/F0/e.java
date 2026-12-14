package F0;

/** MobileStatus.kt */
public enum e {
    Free("FREE"),
    Premium("PREMIUM"),
    Expired("EXPIRED"),
    Error("ERROR"),
    Trial("TRIAL");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final F0.e$a Companion = new F0.e$a(null);
    private final String wire;

    e(String wire) {
        this.wire = wire;
    }

    public static u6.a getEntries() {
        return F0.e.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
