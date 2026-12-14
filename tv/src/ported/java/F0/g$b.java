package F0;

/** SubscriptionStatusResponse.kt */
public enum g$b {
    Monthly("MONTHLY"),
    Yearly("YEARLY");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final F0.g$b$a Companion = new F0.g$b$a(null);
    private final String wire;

    g$b(String wire) {
        this.wire = wire;
    }

    public static u6.a getEntries() {
        return F0.g$b.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
