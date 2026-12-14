package E;

/** FilteringLogEvents.kt */
public final class h$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$D(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$h item2 = (E.h$h) item;
        String text = item2.e();
        view.b("packageName", text);
        E.h item3 = this.e;
        E.h$h item4 = (E.h$h) item3;
        long value = item4.a();
        Long item5 = Long.valueOf(value);
        view.c("creationTime", item5);
        E.h item6 = this.e;
        E.h$h item7 = (E.h$h) item6;
        long value2 = item7.d();
        Long item8 = Long.valueOf(value2);
        view.c("elapsedTime", item8);
        E.h$i item9 = E.h.e;
        E.h item10 = this.e;
        E.h$h item11 = (E.h$h) item10;
        java.net.InetSocketAddress inetSocketAddress = item11.b();
        E.h$i.k(item9, view, "destinationAddress", inetSocketAddress);
        E.h item12 = this.e;
        E.h$h item13 = (E.h$h) item12;
        String text2 = item13.c();
        if (text2 == null) {
            E.h item14 = this.e;
            E.h$h item15 = (E.h$h) item14;
            String text3 = item15.g();
            if (text3 == null) {
                E.h item16 = this.e;
                E.h$h item17 = (E.h$h) item16;
                long value3 = item17.h();
                Long item18 = Long.valueOf(value3);
                view.c("sent", item18);
                E.h item19 = this.e;
                E.h$h item20 = (E.h$h) item19;
                long value4 = item20.f();
                Long item21 = Long.valueOf(value4);
                view.c("received", item21);
                return;
            }
            view.b("requestUrl", text3);
            E.h item22 = this.e;
            E.h$h item23 = (E.h$h) item22;
            long value5 = item23.h();
            Long item24 = Long.valueOf(value5);
            view.c("sent", item24);
            E.h item25 = this.e;
            E.h$h item26 = (E.h$h) item25;
            long value6 = item26.f();
            Long item27 = Long.valueOf(value6);
            view.c("received", item27);
            return;
        }
        view.b("domain", text2);
        E.h item28 = this.e;
        E.h$h item29 = (E.h$h) item28;
        String text4 = item29.g();
        if (text4 == null) {
            E.h item30 = this.e;
            E.h$h item31 = (E.h$h) item30;
            long value7 = item31.h();
            Long item32 = Long.valueOf(value7);
            view.c("sent", item32);
            E.h item33 = this.e;
            E.h$h item34 = (E.h$h) item33;
            long value8 = item34.f();
            Long item35 = Long.valueOf(value8);
            view.c("received", item35);
            return;
        }
        view.b("requestUrl", text4);
        E.h item36 = this.e;
        E.h$h item37 = (E.h$h) item36;
        long value9 = item37.h();
        Long item38 = Long.valueOf(value9);
        view.c("sent", item38);
        E.h item39 = this.e;
        E.h$h item40 = (E.h$h) item39;
        long value10 = item40.f();
        Long item41 = Long.valueOf(value10);
        view.c("received", item41);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
