package F0;

/** LicenseKeyStatus.kt */
public enum c {
    NotExists("NOT_EXISTS"),
    Expired("EXPIRED"),
    MaxComputersExceed("MAX_COMPUTERS_EXCEED"),
    Blocked("BLOCKED"),
    Valid("VALID");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final F0.c$a Companion = new F0.c$a(null);
    private final String wire;

    c(String wire) {
        this.wire = wire;
    }

    public static u6.a getEntries() {
        return F0.c.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
