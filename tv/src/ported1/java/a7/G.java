package a7;

/** ReportLevel.kt */
public enum G {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final a7.G$a Companion = new a7.G$a(null);
    private final String description;

    G(String description) {
        this.description = description;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isIgnore() {
        a7.G item = a7.G.IGNORE;
        if (this != item) {
            return false;
        }
        return true;
    }

    public final boolean isWarning() {
        a7.G item = a7.G.WARN;
        if (this != item) {
            return false;
        }
        return true;
    }
}
