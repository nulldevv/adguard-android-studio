package I6;

/** TypesJVM.kt */
public final class s$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final I6.s$a e;

    static {
        I6.s$a item = new I6.s$a();
        e = item;
    }

    public s$a() {
        super(1, I6.u.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
    }

    public Object invoke(Object object) {
        java.lang.reflect.Type type = (java.lang.reflect.Type) object;
        String text = this.t(type);
        return text;
    }

    public final String t(java.lang.reflect.Type p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return I6.u.b(p0);
    }
}
