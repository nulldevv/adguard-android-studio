package G;

/** FilteringLogEvents.kt */
public final class h$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$x(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h$i item = G.h.e;
        G.h item2 = this.e;
        G.h$e item3 = (G.h$e) item2;
        G.a item4 = item3.b();
        G.h$i.h(item, view, item4);
        G.h item5 = this.e;
        G.h$e item6 = (G.h$e) item5;
        java.util.Map map = item6.c();
        G.h$i.l(item, view, "rules", map);
        G.h item7 = this.e;
        G.h$e item8 = (G.h$e) item7;
        com.adguard.dnslibs.proxy.DnsBlockingReason dnsBlockingReason = item8.d();
        String text = ((Enum) dnsBlockingReason).name();
        view.e("blockingReason", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
