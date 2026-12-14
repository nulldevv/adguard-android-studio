package X6;

/** ReflectJavaAnnotationArguments.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final X6.f a(Object value, q7.f item) {
        kotlin.jvm.internal.p.f(value, "value");
        Class type = value.getClass();
        boolean flag = X6.d.g(type);
        if (!flag) {
            boolean flag2 = value instanceof java.lang.annotation.Annotation;
            if (!flag2) {
                boolean flag3 = value instanceof Object[];
                if (!flag3) {
                    boolean flag4 = value instanceof Class;
                    if (!flag4) {
                        X6.s item2 = new X6.s(item, value);
                        return item2;
                    }
                    Class type2 = (Class) value;
                    X6.m item3 = new X6.m(item, type2);
                    return item3;
                }
                Object[] array = (Object[]) value;
                X6.j item4 = new X6.j(item, array);
                return item4;
            }
            java.lang.annotation.Annotation annotation = (java.lang.annotation.Annotation) value;
            X6.g item5 = new X6.g(item, annotation);
            return item5;
        }
        Enum item6 = (Enum) value;
        X6.q item7 = new X6.q(item, item6);
        return item7;
    }
}
