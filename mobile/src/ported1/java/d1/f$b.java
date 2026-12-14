package d1;

/** DomainStatisticsAssistant.kt */
public enum f$b {
    ColumnIsSubdomainOrDomain("is_subdomain_or_domain");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    f$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.f$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
