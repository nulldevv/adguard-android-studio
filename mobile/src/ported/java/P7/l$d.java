package P7;

/** ReflectJavaClass.kt */
public final class l$d extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final P7.l$d e;

    static {
        P7.l$d item = new P7.l$d();
        e = item;
    }

    public l$d() {
        super(1);
    }

    public final P7.r b(java.lang.reflect.Field p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return new P7.r(p0);
    }

    public final String getName() {
        return "<init>";
    }

    public final A7.e getOwner() {
        Class type = P7.r.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Field field = (java.lang.reflect.Field) object;
        P7.r item = this.b(field);
        return item;
    }
}
