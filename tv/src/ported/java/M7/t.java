package M7;

/** TypeSystemContext.kt */
public enum t {
    IN("in"),
    OUT("out"),
    INV("");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String presentation;

    t(String presentation) {
        this.presentation = presentation;
    }

    public String toString() {
        return this.presentation;
    }
}
