package A7;

/** TypesJVM.kt */
public final class s$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final A7.s$a e;

    static {
        A7.s$a item = new A7.s$a();
        e = item;
    }

    public s$a() {
        super(1, A7.u.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
    }

    public final String b(java.lang.reflect.Type p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return A7.u.b(p0);
    }

    public Object invoke(Object object) {
        java.lang.reflect.Type type = (java.lang.reflect.Type) object;
        String text = this.b(type);
        return text;
    }
}
