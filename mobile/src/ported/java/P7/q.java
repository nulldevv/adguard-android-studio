package P7;

/** ReflectJavaAnnotationArguments.kt */
public final class q extends P7.f implements Z7.m {
    public final Enum c;

    public q(i8.f item, Enum value) {
        super(item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) value, "value");
        this.c = value;
    }

    public i8.b b() {
        Enum item = this.c;
        Class type = item.getClass();
        boolean flag = type.isEnum();
        if (!flag) {
            Class type2 = type.getEnclosingClass();
            kotlin.jvm.internal.p.d((Object) type2);
            return P7.d.a(type2);
        }
        kotlin.jvm.internal.p.d((Object) type);
        return P7.d.a(type);
    }

    public i8.f d() {
        Enum item = this.c;
        String text = item.name();
        return i8.f.j(text);
    }
}
