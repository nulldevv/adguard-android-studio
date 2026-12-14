package I6;

/** TypesJVM.kt */
public final class u$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final I6.u$b e;

    static {
        I6.u$b item = new I6.u$b();
        e = item;
    }

    public u$b() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        Class type2 = this.t(type);
        return type2;
    }

    public final Class t(Class p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return p0.getComponentType();
    }
}
