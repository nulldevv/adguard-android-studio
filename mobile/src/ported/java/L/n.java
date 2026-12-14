package L;

/** ImpExTimelineTerminalsProviderImpl.kt */
public final class n implements L.e, L.o {
    public final java.util.List a;

    public n(android.content.Context context, q4.a ufsAdapter, r4.b zipperFactory, X3.c jsonSerializer, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) ufsAdapter, "ufsAdapter");
        kotlin.jvm.internal.p.g((Object) zipperFactory, "zipperFactory");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        k0.f item = new k0.f(context, (l4.c) ufsAdapter, zipperFactory, jsonSerializer, threading);
        k0.e item2 = new k0.e(context, (l4.c) ufsAdapter, zipperFactory, jsonSerializer, threading);
        k0.d item3 = new k0.d(context, (l4.c) ufsAdapter, zipperFactory, jsonSerializer, threading);
        k0.c item4 = new k0.c(context, (l4.c) ufsAdapter, zipperFactory, jsonSerializer, threading);
        k0.g[] array = new k0.g[4];
        array[0] = item;
        array[1] = item2;
        array[2] = item3;
        array[3] = item4;
        java.util.List list = f7.q.p((Object[]) array);
        this.a = list;
    }

    public k0.b a(int value) {
        return L.o$a.a((L.o) this, value);
    }

    public java.util.List b() {
        return this.a;
    }

    public k0.b c() {
        java.util.List list = this.a;
        Object object = f7.q.n0(list);
        return (k0.b) object;
    }
}
