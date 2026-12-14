package G;

/** FilteringLogEvents.kt */
public final class h$E extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$E(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$s item2 = (G.h$s) item;
        String text = item2.f();
        view.e("packageName", text);
        G.h$i item3 = G.h.e;
        G.h item4 = this.e;
        G.h$s item5 = (G.h$s) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.c();
        G.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        G.h item6 = this.e;
        G.h$s item7 = (G.h$s) item6;
        String text2 = item7.d();
        if (text2 == null) {
            G.h item8 = this.e;
            G.h$s item9 = (G.h$s) item8;
            String text3 = item9.h();
            if (text3 == null) {
                G.h item10 = this.e;
                G.h$s item11 = (G.h$s) item10;
                long value = item11.b();
                Long item12 = Long.valueOf(value);
                view.f("creationTime", item12);
                G.h item13 = this.e;
                G.h$s item14 = (G.h$s) item13;
                long value2 = item14.e();
                Long item15 = Long.valueOf(value2);
                view.f("elapsedTime", item15);
                G.h item16 = this.e;
                G.h$s item17 = (G.h$s) item16;
                com.adguard.filter.NativeFilterRule nativeFilterRule = item17.a();
                G.h$i.i(item3, view, "appliedRule", nativeFilterRule);
                G.h item18 = this.e;
                G.h$s item19 = (G.h$s) item18;
                long value3 = item19.i();
                Long item20 = Long.valueOf(value3);
                view.f("sent", item20);
                G.h item21 = this.e;
                G.h$s item22 = (G.h$s) item21;
                long value4 = item22.g();
                Long item23 = Long.valueOf(value4);
                view.f("received", item23);
                return;
            }
            view.e("requestUrl", text3);
            G.h item24 = this.e;
            G.h$s item25 = (G.h$s) item24;
            long value5 = item25.b();
            Long item26 = Long.valueOf(value5);
            view.f("creationTime", item26);
            G.h item27 = this.e;
            G.h$s item28 = (G.h$s) item27;
            long value6 = item28.e();
            Long item29 = Long.valueOf(value6);
            view.f("elapsedTime", item29);
            G.h item30 = this.e;
            G.h$s item31 = (G.h$s) item30;
            com.adguard.filter.NativeFilterRule nativeFilterRule2 = item31.a();
            G.h$i.i(item3, view, "appliedRule", nativeFilterRule2);
            G.h item32 = this.e;
            G.h$s item33 = (G.h$s) item32;
            long value7 = item33.i();
            Long item34 = Long.valueOf(value7);
            view.f("sent", item34);
            G.h item35 = this.e;
            G.h$s item36 = (G.h$s) item35;
            long value8 = item36.g();
            Long item37 = Long.valueOf(value8);
            view.f("received", item37);
            return;
        }
        view.e("domain", text2);
        G.h item38 = this.e;
        G.h$s item39 = (G.h$s) item38;
        String text4 = item39.h();
        if (text4 == null) {
            G.h item40 = this.e;
            G.h$s item41 = (G.h$s) item40;
            long value9 = item41.b();
            Long item42 = Long.valueOf(value9);
            view.f("creationTime", item42);
            G.h item43 = this.e;
            G.h$s item44 = (G.h$s) item43;
            long value10 = item44.e();
            Long item45 = Long.valueOf(value10);
            view.f("elapsedTime", item45);
            G.h item46 = this.e;
            G.h$s item47 = (G.h$s) item46;
            com.adguard.filter.NativeFilterRule nativeFilterRule3 = item47.a();
            G.h$i.i(item3, view, "appliedRule", nativeFilterRule3);
            G.h item48 = this.e;
            G.h$s item49 = (G.h$s) item48;
            long value11 = item49.i();
            Long item50 = Long.valueOf(value11);
            view.f("sent", item50);
            G.h item51 = this.e;
            G.h$s item52 = (G.h$s) item51;
            long value12 = item52.g();
            Long item53 = Long.valueOf(value12);
            view.f("received", item53);
            return;
        }
        view.e("requestUrl", text4);
        G.h item54 = this.e;
        G.h$s item55 = (G.h$s) item54;
        long value13 = item55.b();
        Long item56 = Long.valueOf(value13);
        view.f("creationTime", item56);
        G.h item57 = this.e;
        G.h$s item58 = (G.h$s) item57;
        long value14 = item58.e();
        Long item59 = Long.valueOf(value14);
        view.f("elapsedTime", item59);
        G.h item60 = this.e;
        G.h$s item61 = (G.h$s) item60;
        com.adguard.filter.NativeFilterRule nativeFilterRule4 = item61.a();
        G.h$i.i(item3, view, "appliedRule", nativeFilterRule4);
        G.h item62 = this.e;
        G.h$s item63 = (G.h$s) item62;
        long value15 = item63.i();
        Long item64 = Long.valueOf(value15);
        view.f("sent", item64);
        G.h item65 = this.e;
        G.h$s item66 = (G.h$s) item65;
        long value16 = item66.g();
        Long item67 = Long.valueOf(value16);
        view.f("received", item67);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
