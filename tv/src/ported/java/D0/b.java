package D0;

/** PeriodicUpdateJobId.kt */
public enum b implements O2.a {
    Unknown("Unknown"),
    ApplicationUpdate("ApplicationUpdate"),
    Filters("Filters"),
    DnsFilters("Dns filters"),
    Extension("Extensions"),
    Safebrowsing("Safebrowsing"),
    CrLiteDbUpdate("CRLite DB update");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String tag;

    b(String tag) {
        this.tag = tag;
    }

    public static u6.a getEntries() {
        return D0.b.$ENTRIES;
    }

    public String getTag() {
        return this.tag;
    }
}
