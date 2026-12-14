package P7;

/** ReflectJavaClass.kt */
public final class l$h extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final P7.l$h e;

    static {
        P7.l$h item = new P7.l$h();
        e = item;
    }

    public l$h() {
        super(1);
    }

    public final P7.u b(java.lang.reflect.Method p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return new P7.u(p0);
    }

    public final String getName() {
        return "<init>";
    }

    public final A7.e getOwner() {
        Class type = P7.u.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        P7.u item = this.b(method);
        return item;
    }
}
