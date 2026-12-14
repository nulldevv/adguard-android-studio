package E;

/** FilteringLogEvents.kt */
public final class h$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$C(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$f item2 = (E.h$f) item;
        String text = item2.e();
        view.b("packageName", text);
        E.h$i item3 = E.h.e;
        E.h item4 = this.e;
        E.h$f item5 = (E.h$f) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.b();
        E.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        E.h item6 = this.e;
        E.h$f item7 = (E.h$f) item6;
        String text2 = item7.c();
        if (text2 == null) {
            E.h item8 = this.e;
            E.h$f item9 = (E.h$f) item8;
            String text3 = item9.f();
            if (text3 == null) {
                E.h item10 = this.e;
                E.h$f item11 = (E.h$f) item10;
                long value = item11.a();
                Long item12 = Long.valueOf(value);
                view.c("creationTime", item12);
                E.h item13 = this.e;
                E.h$f item14 = (E.h$f) item13;
                long value2 = item14.d();
                Long item15 = Long.valueOf(value2);
                view.c("elapsedTime", item15);
                return;
            }
            view.b("requestUrl", text3);
            E.h item16 = this.e;
            E.h$f item17 = (E.h$f) item16;
            long value3 = item17.a();
            Long item18 = Long.valueOf(value3);
            view.c("creationTime", item18);
            E.h item19 = this.e;
            E.h$f item20 = (E.h$f) item19;
            long value4 = item20.d();
            Long item21 = Long.valueOf(value4);
            view.c("elapsedTime", item21);
            return;
        }
        view.b("domain", text2);
        E.h item22 = this.e;
        E.h$f item23 = (E.h$f) item22;
        String text4 = item23.f();
        if (text4 == null) {
            E.h item24 = this.e;
            E.h$f item25 = (E.h$f) item24;
            long value5 = item25.a();
            Long item26 = Long.valueOf(value5);
            view.c("creationTime", item26);
            E.h item27 = this.e;
            E.h$f item28 = (E.h$f) item27;
            long value6 = item28.d();
            Long item29 = Long.valueOf(value6);
            view.c("elapsedTime", item29);
            return;
        }
        view.b("requestUrl", text4);
        E.h item30 = this.e;
        E.h$f item31 = (E.h$f) item30;
        long value7 = item31.a();
        Long item32 = Long.valueOf(value7);
        view.c("creationTime", item32);
        E.h item33 = this.e;
        E.h$f item34 = (E.h$f) item33;
        long value8 = item34.d();
        Long item35 = Long.valueOf(value8);
        view.c("elapsedTime", item35);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
