package u0;

/** Adaptation_N86.kt */
public final class a extends n4.a {
    public final android.content.Context d;

    public a(n4.g adapterFactory, android.content.Context context) {
        super(adapterFactory);
        kotlin.jvm.internal.p.g((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.d = context;
    }

    public n4.b a() {
        this.d();
        n4.b$a item = n4.b$a.a;
        return item;
    }

    public final void d() {
        android.content.Context context = this.d;
        o4.c$a item = new o4.c$a("base", context);
        n4.g item2 = this.c();
        o4.b item3 = item2.e((o4.c) item);
        e4.d item4 = new e4.d("client_hello_split_fragment_size");
        Integer integer = Integer.valueOf(0);
        Integer integer2 = item3.h((e4.c) item4, integer);
        if (integer2 != null) {
            int value = integer2.intValue();
            if (value != 0) {
                return;
            }
            e4.d item5 = new e4.d("client_hello_split_fragment_enabled");
            Boolean item6 = Boolean.FALSE;
            item3.m((e4.c) item5, item6);
            e4.d item7 = new e4.d("client_hello_split_fragment_size");
            Integer integer3 = Integer.valueOf(1);
            item3.t((e4.c) item7, integer3);
            return;
        }
    }
}
