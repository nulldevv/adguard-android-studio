package X6;

/** ReflectJavaClass.kt */
public final class l$b extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final X6.l$b e;

    static {
        X6.l$b item = new X6.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final String getName() {
        return "<init>";
    }

    public final I6.e getOwner() {
        Class type = X6.o.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }

    public Object invoke(Object object) {
        java.lang.reflect.Constructor constructor = (java.lang.reflect.Constructor) object;
        X6.o item = this.t(constructor);
        return item;
    }

    public final X6.o t(java.lang.reflect.Constructor p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return new X6.o(p0);
    }
}
