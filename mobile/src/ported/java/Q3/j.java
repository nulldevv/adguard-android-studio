package Q3;

/** HttpRequestMethod.kt */
public enum j {
    GET("GET"),
    POST("POST");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String value;

    j(String value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return Q3.j.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
