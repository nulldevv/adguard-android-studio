package d1;

/** CompanyStatisticsAssistant.kt */
public enum e$b {
    ColumnCompany("company"),
    ColumnDomain("domain");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    e$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.e$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
