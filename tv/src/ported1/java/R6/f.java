package R6;

/** ClassKind.kt */
public enum f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String codeRepresentation;

    f(String codeRepresentation) {
        this.codeRepresentation = codeRepresentation;
    }

    public final boolean isSingleton() {
        R6.f item = R6.f.OBJECT;
        if (this == item) {
            return true;
        }
        R6.f item2 = R6.f.ENUM_ENTRY;
        if (this != item2) {
            return false;
        }
        return true;
    }
}
