package X6;

/** ReflectJavaAnnotationArguments.kt */
public final class q extends X6.f implements h7.m {
    public final Enum c;

    public q(q7.f item, Enum value) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) value, "value");
        this.c = value;
    }

    public q7.b b() {
        Enum item = this.c;
        Class type = item.getClass();
        boolean flag = type.isEnum();
        if (!flag) {
            Class type2 = type.getEnclosingClass();
            kotlin.jvm.internal.p.c((Object) type2);
            return X6.d.a(type2);
        }
        kotlin.jvm.internal.p.c((Object) type);
        return X6.d.a(type);
    }

    public q7.f d() {
        Enum item = this.c;
        String text = item.name();
        return q7.f.j(text);
    }
}
