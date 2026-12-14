package C3;

/** LogFailures.kt */
public final class g$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final C3.g$c e;

    static {
        C3.g$c item = new C3.g$c();
        e = item;
    }

    public g$c() {
        super(1, C3.h.class, "writeToPlatformLog", "writeToPlatformLog(Ljava/lang/String;)V", 1);
    }

    public final void b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        C3.h.b(p0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.b(text);
        e7.E item = e7.E.a;
        return item;
    }
}
