package J0;

/** PeriodicUpdateJobId.kt */
public enum b implements L3.a {
    Unknown("Unknown"),
    ApplicationUpdate("ApplicationUpdate"),
    Filters("Filters"),
    DnsFilters("Dns filters"),
    Extension("Extensions"),
    Safebrowsing("Safebrowsing"),
    CrLiteDbUpdate("CRLite DB update");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String tag;

    b(String tag) {
        this.tag = tag;
    }

    public static m7.a getEntries() {
        return J0.b.$ENTRIES;
    }

    public String getTag() {
        return this.tag;
    }
}
