package E;

/** FilteringLogEvents.kt */
public final class h$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$x(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h$i item = E.h.e;
        E.h item2 = this.e;
        E.h$e item3 = (E.h$e) item2;
        E.a item4 = item3.b();
        E.h$i.h(item, view, item4);
        E.h item5 = this.e;
        E.h$e item6 = (E.h$e) item5;
        java.util.Map map = item6.c();
        E.h$i.l(item, view, "rules", map);
        E.h item7 = this.e;
        E.h$e item8 = (E.h$e) item7;
        com.adguard.dnslibs.proxy.DnsBlockingReason dnsBlockingReason = item8.a();
        String text = ((Enum) dnsBlockingReason).name();
        view.b("blockingReason", text);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
