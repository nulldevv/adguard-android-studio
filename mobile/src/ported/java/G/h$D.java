package G;

/** FilteringLogEvents.kt */
public final class h$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$D(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$h item2 = (G.h$h) item;
        String text = item2.e();
        view.e("packageName", text);
        G.h item3 = this.e;
        G.h$h item4 = (G.h$h) item3;
        long value = item4.a();
        Long item5 = Long.valueOf(value);
        view.f("creationTime", item5);
        G.h item6 = this.e;
        G.h$h item7 = (G.h$h) item6;
        long value2 = item7.d();
        Long item8 = Long.valueOf(value2);
        view.f("elapsedTime", item8);
        G.h$i item9 = G.h.e;
        G.h item10 = this.e;
        G.h$h item11 = (G.h$h) item10;
        java.net.InetSocketAddress inetSocketAddress = item11.b();
        G.h$i.k(item9, view, "destinationAddress", inetSocketAddress);
        G.h item12 = this.e;
        G.h$h item13 = (G.h$h) item12;
        String text2 = item13.c();
        if (text2 == null) {
            G.h item14 = this.e;
            G.h$h item15 = (G.h$h) item14;
            String text3 = item15.g();
            if (text3 == null) {
                G.h item16 = this.e;
                G.h$h item17 = (G.h$h) item16;
                long value3 = item17.h();
                Long item18 = Long.valueOf(value3);
                view.f("sent", item18);
                G.h item19 = this.e;
                G.h$h item20 = (G.h$h) item19;
                long value4 = item20.f();
                Long item21 = Long.valueOf(value4);
                view.f("received", item21);
                return;
            }
            view.e("requestUrl", text3);
            G.h item22 = this.e;
            G.h$h item23 = (G.h$h) item22;
            long value5 = item23.h();
            Long item24 = Long.valueOf(value5);
            view.f("sent", item24);
            G.h item25 = this.e;
            G.h$h item26 = (G.h$h) item25;
            long value6 = item26.f();
            Long item27 = Long.valueOf(value6);
            view.f("received", item27);
            return;
        }
        view.e("domain", text2);
        G.h item28 = this.e;
        G.h$h item29 = (G.h$h) item28;
        String text4 = item29.g();
        if (text4 == null) {
            G.h item30 = this.e;
            G.h$h item31 = (G.h$h) item30;
            long value7 = item31.h();
            Long item32 = Long.valueOf(value7);
            view.f("sent", item32);
            G.h item33 = this.e;
            G.h$h item34 = (G.h$h) item33;
            long value8 = item34.f();
            Long item35 = Long.valueOf(value8);
            view.f("received", item35);
            return;
        }
        view.e("requestUrl", text4);
        G.h item36 = this.e;
        G.h$h item37 = (G.h$h) item36;
        long value9 = item37.h();
        Long item38 = Long.valueOf(value9);
        view.f("sent", item38);
        G.h item39 = this.e;
        G.h$h item40 = (G.h$h) item39;
        long value10 = item40.f();
        Long item41 = Long.valueOf(value10);
        view.f("received", item41);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
