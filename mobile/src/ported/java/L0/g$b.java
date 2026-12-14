package L0;

/** SubscriptionStatusResponse.kt */
public enum g$b {
    Monthly("MONTHLY"),
    Yearly("YEARLY");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L0.g$b$a Companion = new L0.g$b$a(null);
    private final String wire;

    g$b(String wire) {
        this.wire = wire;
    }

    public static m7.a getEntries() {
        return L0.g$b.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
