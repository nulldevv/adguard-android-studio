package a7;

/** AnnotationQualifierApplicabilityType.kt */
public enum b {
    METHOD_RETURN_TYPE("METHOD"),
    VALUE_PARAMETER("PARAMETER"),
    FIELD("FIELD"),
    TYPE_USE("TYPE_USE"),
    TYPE_PARAMETER_BOUNDS("TYPE_USE"),
    TYPE_PARAMETER("TYPE_PARAMETER");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String javaTarget;

    b(String javaTarget) {
        this.javaTarget = javaTarget;
    }

    public final String getJavaTarget() {
        return this.javaTarget;
    }
}
