package F0;

/** SubscriptionStatusResponse.kt */
public enum g$c {
    Active("ACTIVE"),
    PastDue("PAST_DUE"),
    Deleted("DELETED");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final F0.g$c$a Companion = new F0.g$c$a(null);
    private final String wire;

    g$c(String wire) {
        this.wire = wire;
    }

    public static u6.a getEntries() {
        return F0.g$c.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
