package r0;

/** AppTimelineProviderImpl.kt */
public final class c$b extends kotlin.jvm.internal.r implements t7.a {
    public final r0.c e;

    public c$b(r0.c item) {
        super(0);
        this.e = item;
    }

    public final o4.b a() {
        r0.c item = this.e;
        android.content.Context context = r0.c.c(item);
        r0.c$b$a item2 = r0.c$b$a.e;
        o4.a item3 = new o4.a(context, "encrypted-certificates", (kotlin.jvm.functions.Function1) item2);
        return item3;
    }

    public Object invoke() {
        o4.b item = this.a();
        return item;
    }
}
