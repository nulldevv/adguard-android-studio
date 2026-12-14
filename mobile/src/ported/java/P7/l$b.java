package P7;

/** ReflectJavaClass.kt */
public final class l$b extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final P7.l$b e;

    static {
        P7.l$b item = new P7.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final P7.o b(java.lang.reflect.Constructor p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return new P7.o(p0);
    }

    public final String getName() {
        return "<init>";
    }

    public final A7.e getOwner() {
        Class type = P7.o.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Constructor constructor = (java.lang.reflect.Constructor) object;
        P7.o item = this.b(constructor);
        return item;
    }
}
