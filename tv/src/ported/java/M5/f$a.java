package M5;

/** Internal.kt */
public final class f$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final M5.f$a e;

    static {
        M5.f$a item = new M5.f$a();
        e = item;
    }

    public f$a() {
        super(1);
    }

    public final String getName() {
        return "sanitize";
    }

    public final I6.e getOwner() {
        Class type = M5.f.class;
        return kotlin.jvm.internal.G.d(type, "wire-runtime");
    }

    public final String getSignature() {
        return "sanitize(Ljava/lang/String;)Ljava/lang/String;";
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.invoke(text);
        return text2;
    }

    public final String invoke(String p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return M5.d.f(p0);
    }
}
