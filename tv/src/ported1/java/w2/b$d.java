package w2;

/** CrashReportingManager.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w2.b e;

    public b$d(w2.b item) {
        super(1);
        this.e = item;
    }

    public final void a(w2.f options) {
        kotlin.jvm.internal.p.f((Object) options, "options");
        w2.b item = this.e;
        w2.c item2 = w2.b.g(item);
        String text = item2.d();
        options.f(text);
        w2.b item3 = this.e;
        w2.c item4 = w2.b.g(item3);
        String text2 = item4.h();
        options.a(text2);
        w2.b item5 = this.e;
        w2.c item6 = w2.b.g(item5);
        String text3 = item6.f();
        options.d(text3);
        options.b(true);
        options.e(true);
        options.c(false);
        options.g(false);
    }

    public Object invoke(Object object) {
        w2.f item = (w2.f) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
