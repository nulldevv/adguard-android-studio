package E6;

/** Internal.kt */
public final class f$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final E6.f$a e;

    static {
        E6.f$a item = new E6.f$a();
        e = item;
    }

    public f$a() {
        super(1);
    }

    public final String getName() {
        return "sanitize";
    }

    public final A7.e getOwner() {
        Class type = E6.f.class;
        return kotlin.jvm.internal.H.d(type, "wire-runtime");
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
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return E6.d.f(p0);
    }
}
