package S7;

/** ReportLevel.kt */
public enum G {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final S7.G$a Companion = new S7.G$a(null);
    private final String description;

    G(String description) {
        this.description = description;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isIgnore() {
        S7.G item = S7.G.IGNORE;
        if (this != item) {
            return false;
        }
        return true;
    }

    public final boolean isWarning() {
        S7.G item = S7.G.WARN;
        if (this != item) {
            return false;
        }
        return true;
    }
}
