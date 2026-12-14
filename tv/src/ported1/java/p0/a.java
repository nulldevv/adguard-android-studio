package p0;

/** Adaptation_N86.kt */
public final class a extends q3.a {
    public final android.content.Context d;

    public a(q3.g adapterFactory, android.content.Context context) {
        super(adapterFactory);
        kotlin.jvm.internal.p.f((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.d = context;
    }

    public q3.b a() {
        this.d();
        q3.b$a item = q3.b$a.a;
        return item;
    }

    public final void d() {
        android.content.Context context = this.d;
        r3.c$a item = new r3.c$a("base", context);
        q3.g item2 = this.c();
        r3.b item3 = item2.a((r3.c) item);
        h3.d item4 = new h3.d("client_hello_split_fragment_size");
        Integer integer = Integer.valueOf(0);
        Integer integer2 = item3.p((h3.c) item4, integer);
        if (integer2 != null) {
            int value = integer2.intValue();
            if (value != 0) {
                return;
            }
            h3.d item5 = new h3.d("client_hello_split_fragment_enabled");
            Boolean item6 = Boolean.FALSE;
            item3.q((h3.c) item5, item6);
            h3.d item7 = new h3.d("client_hello_split_fragment_size");
            Integer integer3 = Integer.valueOf(1);
            item3.n((h3.c) item7, integer3);
            return;
        }
    }
}
