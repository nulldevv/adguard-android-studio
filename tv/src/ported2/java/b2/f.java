package b2;

/** TvDialogAboutViewModel.kt */
public final class f extends androidx.lifecycle.ViewModel {
    public static final b2.f$a d;
    public static final F2.n e;
    public final android.content.Context a;
    public final c4.h b;
    public final p2.K c;

    static {
        b2.f$a item = new b2.f$a((kotlin.jvm.internal.h) null);
        d = item;
        F2.q item2 = F2.q.a;
        Class type = b2.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        e = item3;
    }

    public f(android.content.Context context, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = context;
        c4.h item = new c4.h();
        this.b = item;
        p2.K item2 = threading.b("tv-dialog-about-vm");
        this.c = item2;
    }

    public static final android.content.Context a(b2.f item) {
        return item.a;
    }

    public static final F2.n b() {
        return b2.f.e;
    }

    public final c4.h c() {
        return this.b;
    }

    public final void d(int value) {
        p2.K item = this.c;
        b2.f$b item2 = new b2.f$b(this, value);
        ((p2.O) item).a((B6.a) item2);
    }
}
