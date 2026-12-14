package L0;

/** LicenseKeyStatus.kt */
public enum c {
    NotExists("NOT_EXISTS"),
    Expired("EXPIRED"),
    MaxComputersExceed("MAX_COMPUTERS_EXCEED"),
    Blocked("BLOCKED"),
    Valid("VALID");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L0.c$a Companion = new L0.c$a(null);
    private final String wire;

    c(String wire) {
        this.wire = wire;
    }

    public static m7.a getEntries() {
        return L0.c.$ENTRIES;
    }

    public final String getWire() {
        return this.wire;
    }
}
