package G;

/** FilteringLogEvents.kt */
public final class h$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$A(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$c item2 = (G.h$c) item;
        String text = item2.f();
        view.e("packageName", text);
        G.h$i item3 = G.h.e;
        G.h item4 = this.e;
        G.h$c item5 = (G.h$c) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.b();
        G.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        G.h item6 = this.e;
        G.h$c item7 = (G.h$c) item6;
        String text2 = item7.c();
        if (text2 == null) {
            G.h item8 = this.e;
            G.h$c item9 = (G.h$c) item8;
            long value = item9.a();
            Long item10 = Long.valueOf(value);
            view.f("creationTime", item10);
            G.h item11 = this.e;
            G.h$c item12 = (G.h$c) item11;
            long value2 = item12.d();
            Long item13 = Long.valueOf(value2);
            view.f("elapsedTime", item13);
            G.h item14 = this.e;
            G.h$c item15 = (G.h$c) item14;
            String text3 = item15.g();
            if (text3 == null) {
                G.h item16 = this.e;
                G.h$c item17 = (G.h$c) item16;
                H.w item18 = item17.e();
                if (item18 == null) {
                    return;
                }
                view.c("firewallBlockingStrategy", (X3.b) item18);
                return;
            }
            view.e("requestUrl", text3);
            G.h item19 = this.e;
            G.h$c item20 = (G.h$c) item19;
            H.w item21 = item20.e();
            if (item21 == null) {
                return;
            }
            view.c("firewallBlockingStrategy", (X3.b) item21);
            return;
        }
        view.e("domain", text2);
        G.h item22 = this.e;
        G.h$c item23 = (G.h$c) item22;
        long value3 = item23.a();
        Long item24 = Long.valueOf(value3);
        view.f("creationTime", item24);
        G.h item25 = this.e;
        G.h$c item26 = (G.h$c) item25;
        long value4 = item26.d();
        Long item27 = Long.valueOf(value4);
        view.f("elapsedTime", item27);
        G.h item28 = this.e;
        G.h$c item29 = (G.h$c) item28;
        String text4 = item29.g();
        if (text4 == null) {
            G.h item30 = this.e;
            G.h$c item31 = (G.h$c) item30;
            H.w item32 = item31.e();
            if (item32 == null) {
                return;
            }
            view.c("firewallBlockingStrategy", (X3.b) item32);
            return;
        }
        view.e("requestUrl", text4);
        G.h item33 = this.e;
        G.h$c item34 = (G.h$c) item33;
        H.w item35 = item34.e();
        if (item35 == null) {
            return;
        }
        view.c("firewallBlockingStrategy", (X3.b) item35);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
