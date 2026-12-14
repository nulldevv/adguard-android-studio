package P7;

/** ReflectJavaClass.kt */
public final class l$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final P7.l$c e;

    static {
        P7.l$c item = new P7.l$c();
        e = item;
    }

    public l$c() {
        super(1);
    }

    public final Boolean b(java.lang.reflect.Member p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        boolean flag = p0.isSynthetic();
        return Boolean.valueOf(flag);
    }

    public final String getName() {
        return "isSynthetic";
    }

    public final A7.e getOwner() {
        Class type = java.lang.reflect.Member.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "isSynthetic()Z";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Member member = (java.lang.reflect.Member) object;
        Boolean item = this.b(member);
        return item;
    }
}
