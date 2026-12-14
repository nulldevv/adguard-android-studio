package m0;

/** AppTimelineProviderImpl.kt */
public final class c$b extends kotlin.jvm.internal.r implements B6.a {
    public final m0.c e;

    public c$b(m0.c item) {
        super(0);
        this.e = item;
    }

    public final r3.b a() {
        m0.c item = this.e;
        android.content.Context context = m0.c.c(item);
        m0.c$b$a item2 = m0.c$b$a.e;
        r3.a item3 = new r3.a(context, "encrypted-certificates", (kotlin.jvm.functions.Function1) item2);
        return item3;
    }

    public Object invoke() {
        r3.b item = this.a();
        return item;
    }
}
