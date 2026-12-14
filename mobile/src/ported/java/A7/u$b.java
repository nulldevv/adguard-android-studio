package A7;

/** TypesJVM.kt */
public final class u$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final A7.u$b e;

    static {
        A7.u$b item = new A7.u$b();
        e = item;
    }

    public u$b() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    public final Class b(Class p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return p0.getComponentType();
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        Class type2 = this.b(type);
        return type2;
    }
}
