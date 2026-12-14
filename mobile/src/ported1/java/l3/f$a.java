package l3;

/** KitUncaughtErrorHandler.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final l3.f$a e;

    static {
        l3.f$a item = new l3.f$a();
        e = item;
    }

    public f$a() {
        super(2);
    }

    public final void a(Throwable failure, String text) {
        kotlin.jvm.internal.p.g((Object) failure, "failure");
        kotlin.jvm.internal.p.g((Object) text, "<anonymous parameter 1>");
        l3.g.a(failure);
    }

    public Object invoke(Object object, Object object2) {
        Throwable throwable = (Throwable) object;
        String text = (String) object2;
        this.a(throwable, text);
        e7.E item = e7.E.a;
        return item;
    }
}
