package F2;

/** LogFailures.kt */
public final class g$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final F2.g$c e;

    static {
        F2.g$c item = new F2.g$c();
        e = item;
    }

    public g$c() {
        super(1, F2.h.class, "writeToPlatformLog", "writeToPlatformLog(Ljava/lang/String;)V", 1);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.t(text);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(String p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        F2.h.b(p0);
    }
}
