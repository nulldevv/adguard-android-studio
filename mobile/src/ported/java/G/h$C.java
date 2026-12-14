package G;

/** FilteringLogEvents.kt */
public final class h$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$C(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$f item2 = (G.h$f) item;
        String text = item2.e();
        view.e("packageName", text);
        G.h$i item3 = G.h.e;
        G.h item4 = this.e;
        G.h$f item5 = (G.h$f) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.b();
        G.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        G.h item6 = this.e;
        G.h$f item7 = (G.h$f) item6;
        String text2 = item7.c();
        if (text2 == null) {
            G.h item8 = this.e;
            G.h$f item9 = (G.h$f) item8;
            String text3 = item9.f();
            if (text3 == null) {
                G.h item10 = this.e;
                G.h$f item11 = (G.h$f) item10;
                long value = item11.a();
                Long item12 = Long.valueOf(value);
                view.f("creationTime", item12);
                G.h item13 = this.e;
                G.h$f item14 = (G.h$f) item13;
                long value2 = item14.d();
                Long item15 = Long.valueOf(value2);
                view.f("elapsedTime", item15);
                return;
            }
            view.e("requestUrl", text3);
            G.h item16 = this.e;
            G.h$f item17 = (G.h$f) item16;
            long value3 = item17.a();
            Long item18 = Long.valueOf(value3);
            view.f("creationTime", item18);
            G.h item19 = this.e;
            G.h$f item20 = (G.h$f) item19;
            long value4 = item20.d();
            Long item21 = Long.valueOf(value4);
            view.f("elapsedTime", item21);
            return;
        }
        view.e("domain", text2);
        G.h item22 = this.e;
        G.h$f item23 = (G.h$f) item22;
        String text4 = item23.f();
        if (text4 == null) {
            G.h item24 = this.e;
            G.h$f item25 = (G.h$f) item24;
            long value5 = item25.a();
            Long item26 = Long.valueOf(value5);
            view.f("creationTime", item26);
            G.h item27 = this.e;
            G.h$f item28 = (G.h$f) item27;
            long value6 = item28.d();
            Long item29 = Long.valueOf(value6);
            view.f("elapsedTime", item29);
            return;
        }
        view.e("requestUrl", text4);
        G.h item30 = this.e;
        G.h$f item31 = (G.h$f) item30;
        long value7 = item31.a();
        Long item32 = Long.valueOf(value7);
        view.f("creationTime", item32);
        G.h item33 = this.e;
        G.h$f item34 = (G.h$f) item33;
        long value8 = item34.d();
        Long item35 = Long.valueOf(value8);
        view.f("elapsedTime", item35);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
