package J7;

/** ClassKind.kt */
public enum f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String codeRepresentation;

    f(String codeRepresentation) {
        this.codeRepresentation = codeRepresentation;
    }

    public final boolean isSingleton() {
        J7.f item = J7.f.OBJECT;
        if (this == item) {
            return true;
        }
        J7.f item2 = J7.f.ENUM_ENTRY;
        if (this != item2) {
            return false;
        }
        return true;
    }
}
