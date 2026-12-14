package T2;

/** HttpRequestMethod.kt */
public enum j {
    GET("GET"),
    POST("POST");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String value;

    j(String value) {
        this.value = value;
    }

    public static u6.a getEntries() {
        return T2.j.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
