package t3;

/** CrashReportingManager.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t3.b e;

    public b$d(t3.b item) {
        super(1);
        this.e = item;
    }

    public final void a(t3.f options) {
        kotlin.jvm.internal.p.g((Object) options, "options");
        t3.b item = this.e;
        t3.c item2 = t3.b.g(item);
        String text = item2.d();
        options.f(text);
        t3.b item3 = this.e;
        t3.c item4 = t3.b.g(item3);
        String text2 = item4.h();
        options.a(text2);
        t3.b item5 = this.e;
        t3.c item6 = t3.b.g(item5);
        String text3 = item6.f();
        options.d(text3);
        options.b(true);
        options.e(true);
        options.c(false);
        options.g(false);
    }

    public Object invoke(Object object) {
        t3.f item = (t3.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
