package E8;

/** TypeSystemContext.kt */
public enum t {
    IN("in"),
    OUT("out"),
    INV("");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String presentation;

    t(String presentation) {
        this.presentation = presentation;
    }

    public String toString() {
        return this.presentation;
    }
}
