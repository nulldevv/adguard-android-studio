package P7;

/** ReflectJavaAnnotationArguments.kt */
public final class g extends P7.f implements Z7.c {
    public final java.lang.annotation.Annotation c;

    public g(i8.f item, java.lang.annotation.Annotation annotation) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) annotation, "annotation");
        this.c = annotation;
    }

    public Z7.a a() {
        java.lang.annotation.Annotation annotation = this.c;
        P7.e item = new P7.e(annotation);
        return item;
    }
}
