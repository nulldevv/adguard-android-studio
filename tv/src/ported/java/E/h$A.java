package E;

/** FilteringLogEvents.kt */
public final class h$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$A(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$c item2 = (E.h$c) item;
        String text = item2.f();
        view.b("packageName", text);
        E.h$i item3 = E.h.e;
        E.h item4 = this.e;
        E.h$c item5 = (E.h$c) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.b();
        E.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        E.h item6 = this.e;
        E.h$c item7 = (E.h$c) item6;
        String text2 = item7.c();
        if (text2 == null) {
            E.h item8 = this.e;
            E.h$c item9 = (E.h$c) item8;
            long value = item9.a();
            Long item10 = Long.valueOf(value);
            view.c("creationTime", item10);
            E.h item11 = this.e;
            E.h$c item12 = (E.h$c) item11;
            long value2 = item12.d();
            Long item13 = Long.valueOf(value2);
            view.c("elapsedTime", item13);
            E.h item14 = this.e;
            E.h$c item15 = (E.h$c) item14;
            String text3 = item15.g();
            if (text3 == null) {
                E.h item16 = this.e;
                E.h$c item17 = (E.h$c) item16;
                F.w item18 = item17.e();
                if (item18 == null) {
                    return;
                }
                view.n("firewallBlockingStrategy", (a3.b) item18);
                return;
            }
            view.b("requestUrl", text3);
            E.h item19 = this.e;
            E.h$c item20 = (E.h$c) item19;
            F.w item21 = item20.e();
            if (item21 == null) {
                return;
            }
            view.n("firewallBlockingStrategy", (a3.b) item21);
            return;
        }
        view.b("domain", text2);
        E.h item22 = this.e;
        E.h$c item23 = (E.h$c) item22;
        long value3 = item23.a();
        Long item24 = Long.valueOf(value3);
        view.c("creationTime", item24);
        E.h item25 = this.e;
        E.h$c item26 = (E.h$c) item25;
        long value4 = item26.d();
        Long item27 = Long.valueOf(value4);
        view.c("elapsedTime", item27);
        E.h item28 = this.e;
        E.h$c item29 = (E.h$c) item28;
        String text4 = item29.g();
        if (text4 == null) {
            E.h item30 = this.e;
            E.h$c item31 = (E.h$c) item30;
            F.w item32 = item31.e();
            if (item32 == null) {
                return;
            }
            view.n("firewallBlockingStrategy", (a3.b) item32);
            return;
        }
        view.b("requestUrl", text4);
        E.h item33 = this.e;
        E.h$c item34 = (E.h$c) item33;
        F.w item35 = item34.e();
        if (item35 == null) {
            return;
        }
        view.n("firewallBlockingStrategy", (a3.b) item35);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
