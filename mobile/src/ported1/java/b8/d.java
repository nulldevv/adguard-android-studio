package b8;

/** AbstractBinaryClassAnnotationLoader.kt */
public final class d extends b8.b$a {
    public final java.util.Map a;
    public final java.util.Map b;
    public final java.util.Map c;

    public d(java.util.Map memberAnnotations, java.util.Map propertyConstants, java.util.Map annotationParametersDefaultValues) {
        super();
        kotlin.jvm.internal.p.g((Object) memberAnnotations, "memberAnnotations");
        kotlin.jvm.internal.p.g((Object) propertyConstants, "propertyConstants");
        kotlin.jvm.internal.p.g((Object) annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.a = memberAnnotations;
        this.b = propertyConstants;
        this.c = annotationParametersDefaultValues;
    }

    public java.util.Map a() {
        return this.a;
    }

    public final java.util.Map b() {
        return this.c;
    }

    public final java.util.Map c() {
        return this.b;
    }
}
