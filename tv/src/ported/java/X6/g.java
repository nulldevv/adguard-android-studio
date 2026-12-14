package X6;

/** ReflectJavaAnnotationArguments.kt */
public final class g extends X6.f implements h7.c {
    public final java.lang.annotation.Annotation c;

    public g(q7.f item, java.lang.annotation.Annotation annotation) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) annotation, "annotation");
        this.c = annotation;
    }

    public h7.a a() {
        java.lang.annotation.Annotation annotation = this.c;
        X6.e item = new X6.e(annotation);
        return item;
    }
}
