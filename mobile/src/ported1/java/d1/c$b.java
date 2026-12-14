package d1;

/** ApplicationStatisticsAssistant.kt */
public enum c$b {
    ColumnCompanyId("company_id");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String key;

    c$b(String key) {
        this.key = key;
    }

    public static m7.a getEntries() {
        return d1.c$b.$ENTRIES;
    }

    public String getKey() {
        return this.key;
    }
}
