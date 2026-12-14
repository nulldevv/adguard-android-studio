package C8;

/** ErrorEntity.kt */
public enum b {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String debugText;

    b(String debugText) {
        this.debugText = debugText;
    }

    public final String getDebugText() {
        return this.debugText;
    }
}
