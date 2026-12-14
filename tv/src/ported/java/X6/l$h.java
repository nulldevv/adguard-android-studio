package X6;

/** ReflectJavaClass.kt */
public final class l$h extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final X6.l$h e;

    static {
        X6.l$h item = new X6.l$h();
        e = item;
    }

    public l$h() {
        super(1);
    }

    public final String getName() {
        return "<init>";
    }

    public final I6.e getOwner() {
        Class type = X6.u.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        X6.u item = this.t(method);
        return item;
    }

    public final X6.u t(java.lang.reflect.Method p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return new X6.u(p0);
    }
}
