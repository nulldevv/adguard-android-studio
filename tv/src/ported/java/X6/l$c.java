package X6;

/** ReflectJavaClass.kt */
public final class l$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final X6.l$c e;

    static {
        X6.l$c item = new X6.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final String getName() {
        return "isSynthetic";
    }

    public final I6.e getOwner() {
        Class type = java.lang.reflect.Member.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "isSynthetic()Z";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Member member = (java.lang.reflect.Member) object;
        Boolean item = this.t(member);
        return item;
    }

    public final Boolean t(java.lang.reflect.Member p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        boolean flag = p0.isSynthetic();
        return Boolean.valueOf(flag);
    }
}
