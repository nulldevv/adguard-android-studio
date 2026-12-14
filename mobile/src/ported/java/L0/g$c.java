package L0;

/** SubscriptionStatusResponse.kt */
public enum g$c {
    Active("ACTIVE"),
    PastDue("PAST_DUE"),
    Deleted("DELETED");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L0.g$c$a Companion = new L0.g$c$a(null);
    private final String wire;

    g$c(String wire) {
        this.wire = wire;
    }

    public static m7.a getEntries() {
        return L0.g$c.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
