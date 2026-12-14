package X6;

/** ReflectJavaClass.kt */
public final class l$d extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final X6.l$d e;

    static {
        X6.l$d item = new X6.l$d();
        e = item;
    }

    public l$d() {
        super(1);
    }

    public final String getName() {
        return "<init>";
    }

    public final I6.e getOwner() {
        Class type = X6.r.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Field field = (java.lang.reflect.Field) object;
        X6.r item = this.t(field);
        return item;
    }

    public final X6.r t(java.lang.reflect.Field p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return new X6.r(p0);
    }
}
