package X0;

/** IndexAssistant.kt */
public enum g$a {
    IdxAverageTime("idx_average_time"),
    IdxCompanyId("idx_company_id"),
    IdxCompanyDomain("idx_company_domain"),
    IdxPackageName("idx_package_name");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String key;

    g$a(String key) {
        this.key = key;
    }

    public static u6.a getEntries() {
        return X0.g$a.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
