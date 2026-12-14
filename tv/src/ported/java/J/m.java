package J;

/** ImpExTimelineTerminalsProviderImpl.kt */
public final class m implements J.d, J.n {
    public final java.util.List a;

    public m(android.content.Context context, t3.a ufsAdapter, u3.b zipperFactory, a3.c jsonSerializer, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) ufsAdapter, "ufsAdapter");
        kotlin.jvm.internal.p.f((Object) zipperFactory, "zipperFactory");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        g0.f item = new g0.f(context, (o3.a) ufsAdapter, zipperFactory, jsonSerializer, threading);
        g0.e item2 = new g0.e(context, (o3.a) ufsAdapter, zipperFactory, jsonSerializer, threading);
        g0.d item3 = new g0.d(context, (o3.a) ufsAdapter, zipperFactory, jsonSerializer, threading);
        g0.c item4 = new g0.c(context, (o3.a) ufsAdapter, zipperFactory, jsonSerializer, threading);
        g0.g[] array = new g0.g[4];
        array[0] = item;
        array[1] = item2;
        array[2] = item3;
        array[3] = item4;
        java.util.List list = n6.q.p((Object[]) array);
        this.a = list;
    }

    public g0.b a() {
        java.util.List list = this.a;
        Object object = n6.q.o0(list);
        return (g0.b) object;
    }
}
