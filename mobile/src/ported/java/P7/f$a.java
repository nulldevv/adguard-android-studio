package P7;

/** ReflectJavaAnnotationArguments.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final P7.f a(Object value, i8.f item) {
        kotlin.jvm.internal.p.g(value, "value");
        Class type = value.getClass();
        boolean flag = P7.d.g(type);
        if (!flag) {
            boolean flag2 = value instanceof java.lang.annotation.Annotation;
            if (!flag2) {
                boolean flag3 = value instanceof Object[];
                if (!flag3) {
                    boolean flag4 = value instanceof Class;
                    if (!flag4) {
                        P7.s item2 = new P7.s(item, value);
                        return item2;
                    }
                    Class type2 = (Class) value;
                    P7.m item3 = new P7.m(item, type2);
                    return item3;
                }
                Object[] array = (Object[]) value;
                P7.j item4 = new P7.j(item, array);
                return item4;
            }
            java.lang.annotation.Annotation annotation = (java.lang.annotation.Annotation) value;
            P7.g item5 = new P7.g(item, annotation);
            return item5;
        }
        Enum item6 = (Enum) value;
        P7.q item7 = new P7.q(item, item6);
        return item7;
    }
}
