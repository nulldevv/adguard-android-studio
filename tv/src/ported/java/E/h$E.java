package E;

/** FilteringLogEvents.kt */
public final class h$E extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$E(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$s item2 = (E.h$s) item;
        String text = item2.f();
        view.b("packageName", text);
        E.h$i item3 = E.h.e;
        E.h item4 = this.e;
        E.h$s item5 = (E.h$s) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.c();
        E.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        E.h item6 = this.e;
        E.h$s item7 = (E.h$s) item6;
        String text2 = item7.d();
        if (text2 == null) {
            E.h item8 = this.e;
            E.h$s item9 = (E.h$s) item8;
            String text3 = item9.h();
            if (text3 == null) {
                E.h item10 = this.e;
                E.h$s item11 = (E.h$s) item10;
                long value = item11.b();
                Long item12 = Long.valueOf(value);
                view.c("creationTime", item12);
                E.h item13 = this.e;
                E.h$s item14 = (E.h$s) item13;
                long value2 = item14.e();
                Long item15 = Long.valueOf(value2);
                view.c("elapsedTime", item15);
                E.h item16 = this.e;
                E.h$s item17 = (E.h$s) item16;
                com.adguard.filter.NativeFilterRule nativeFilterRule = item17.a();
                E.h$i.i(item3, view, "appliedRule", nativeFilterRule);
                E.h item18 = this.e;
                E.h$s item19 = (E.h$s) item18;
                long value3 = item19.i();
                Long item20 = Long.valueOf(value3);
                view.c("sent", item20);
                E.h item21 = this.e;
                E.h$s item22 = (E.h$s) item21;
                long value4 = item22.g();
                Long item23 = Long.valueOf(value4);
                view.c("received", item23);
                return;
            }
            view.b("requestUrl", text3);
            E.h item24 = this.e;
            E.h$s item25 = (E.h$s) item24;
            long value5 = item25.b();
            Long item26 = Long.valueOf(value5);
            view.c("creationTime", item26);
            E.h item27 = this.e;
            E.h$s item28 = (E.h$s) item27;
            long value6 = item28.e();
            Long item29 = Long.valueOf(value6);
            view.c("elapsedTime", item29);
            E.h item30 = this.e;
            E.h$s item31 = (E.h$s) item30;
            com.adguard.filter.NativeFilterRule nativeFilterRule2 = item31.a();
            E.h$i.i(item3, view, "appliedRule", nativeFilterRule2);
            E.h item32 = this.e;
            E.h$s item33 = (E.h$s) item32;
            long value7 = item33.i();
            Long item34 = Long.valueOf(value7);
            view.c("sent", item34);
            E.h item35 = this.e;
            E.h$s item36 = (E.h$s) item35;
            long value8 = item36.g();
            Long item37 = Long.valueOf(value8);
            view.c("received", item37);
            return;
        }
        view.b("domain", text2);
        E.h item38 = this.e;
        E.h$s item39 = (E.h$s) item38;
        String text4 = item39.h();
        if (text4 == null) {
            E.h item40 = this.e;
            E.h$s item41 = (E.h$s) item40;
            long value9 = item41.b();
            Long item42 = Long.valueOf(value9);
            view.c("creationTime", item42);
            E.h item43 = this.e;
            E.h$s item44 = (E.h$s) item43;
            long value10 = item44.e();
            Long item45 = Long.valueOf(value10);
            view.c("elapsedTime", item45);
            E.h item46 = this.e;
            E.h$s item47 = (E.h$s) item46;
            com.adguard.filter.NativeFilterRule nativeFilterRule3 = item47.a();
            E.h$i.i(item3, view, "appliedRule", nativeFilterRule3);
            E.h item48 = this.e;
            E.h$s item49 = (E.h$s) item48;
            long value11 = item49.i();
            Long item50 = Long.valueOf(value11);
            view.c("sent", item50);
            E.h item51 = this.e;
            E.h$s item52 = (E.h$s) item51;
            long value12 = item52.g();
            Long item53 = Long.valueOf(value12);
            view.c("received", item53);
            return;
        }
        view.b("requestUrl", text4);
        E.h item54 = this.e;
        E.h$s item55 = (E.h$s) item54;
        long value13 = item55.b();
        Long item56 = Long.valueOf(value13);
        view.c("creationTime", item56);
        E.h item57 = this.e;
        E.h$s item58 = (E.h$s) item57;
        long value14 = item58.e();
        Long item59 = Long.valueOf(value14);
        view.c("elapsedTime", item59);
        E.h item60 = this.e;
        E.h$s item61 = (E.h$s) item60;
        com.adguard.filter.NativeFilterRule nativeFilterRule4 = item61.a();
        E.h$i.i(item3, view, "appliedRule", nativeFilterRule4);
        E.h item62 = this.e;
        E.h$s item63 = (E.h$s) item62;
        long value15 = item63.i();
        Long item64 = Long.valueOf(value15);
        view.c("sent", item64);
        E.h item65 = this.e;
        E.h$s item66 = (E.h$s) item65;
        long value16 = item66.g();
        Long item67 = Long.valueOf(value16);
        view.c("received", item67);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
