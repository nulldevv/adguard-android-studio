package d1;

/** IndexAssistant.kt */
public enum g$a {
    IdxAverageTime("idx_average_time"),
    IdxCompanyId("idx_company_id"),
    IdxCompanyDomain("idx_company_domain"),
    IdxPackageName("idx_package_name");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    g$a(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.g$a.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
