package o2;

/** KitUncaughtErrorHandler.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.f$a e;

    static {
        o2.f$a item = new o2.f$a();
        e = item;
    }

    public f$a() {
        super(2);
    }

    public final void a(Throwable failure, String text) {
        kotlin.jvm.internal.p.f((Object) failure, "failure");
        kotlin.jvm.internal.p.f((Object) text, "<anonymous parameter 1>");
        o2.g.a(failure);
    }

    public Object invoke(Object object, Object object2) {
        Throwable throwable = (Throwable) object;
        String text = (String) object2;
        this.a(throwable, text);
        m6.E item = m6.E.a;
        return item;
    }
}
