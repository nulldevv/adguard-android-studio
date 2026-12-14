package L0;

/** MobileStatus.kt */
public enum e {
    Free("FREE"),
    Premium("PREMIUM"),
    Expired("EXPIRED"),
    Error("ERROR"),
    Trial("TRIAL");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L0.e$a Companion = new L0.e$a(null);
    private final String wire;

    e(String wire) {
        this.wire = wire;
    }

    public static m7.a getEntries() {
        return L0.e.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
