package G;

/** FilteringLogEvents.kt */
public final class h$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.h e;

    public h$B(G.h item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G.h item = this.e;
        G.h$d item2 = (G.h$d) item;
        String text = item2.f();
        view.e("packageName", text);
        G.h$i item3 = G.h.e;
        G.h item4 = this.e;
        G.h$d item5 = (G.h$d) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.c();
        G.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        G.h item6 = this.e;
        G.h$d item7 = (G.h$d) item6;
        String text2 = item7.d();
        if (text2 == null) {
            G.h item8 = this.e;
            G.h$d item9 = (G.h$d) item8;
            String text3 = item9.h();
            if (text3 == null) {
                G.h item10 = this.e;
                G.h$d item11 = (G.h$d) item10;
                long value = item11.b();
                Long item12 = Long.valueOf(value);
                view.f("creationTime", item12);
                G.h item13 = this.e;
                G.h$d item14 = (G.h$d) item13;
                long value2 = item14.e();
                Long item15 = Long.valueOf(value2);
                view.f("elapsedTime", item15);
                G.h item16 = this.e;
                G.h$d item17 = (G.h$d) item16;
                com.adguard.filter.NativeFilterRule nativeFilterRule = item17.a();
                G.h$i.i(item3, view, "appliedRule", nativeFilterRule);
                G.h item18 = this.e;
                G.h$d item19 = (G.h$d) item18;
                java.util.EnumSet enumSet = item19.g();
                if (enumSet != null) {
                    java.util.List list = f7.q.Z0((Iterable) enumSet);
                    G.h$B$a item20 = G.h$B$a.e;
                    view.h("requestBlockedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item20);
                    return;
                }
                return;
            }
            view.e("requestUrl", text3);
            G.h item21 = this.e;
            G.h$d item22 = (G.h$d) item21;
            long value3 = item22.b();
            Long item23 = Long.valueOf(value3);
            view.f("creationTime", item23);
            G.h item24 = this.e;
            G.h$d item25 = (G.h$d) item24;
            long value4 = item25.e();
            Long item26 = Long.valueOf(value4);
            view.f("elapsedTime", item26);
            G.h item27 = this.e;
            G.h$d item28 = (G.h$d) item27;
            com.adguard.filter.NativeFilterRule nativeFilterRule2 = item28.a();
            G.h$i.i(item3, view, "appliedRule", nativeFilterRule2);
            G.h item29 = this.e;
            G.h$d item30 = (G.h$d) item29;
            java.util.EnumSet enumSet2 = item30.g();
            if (enumSet2 != null) {
                java.util.List list2 = f7.q.Z0((Iterable) enumSet2);
                G.h$B$a item31 = G.h$B$a.e;
                view.h("requestBlockedReason", (Iterable) list2, (kotlin.jvm.functions.Function2) item31);
                return;
            }
            return;
        }
        view.e("domain", text2);
        G.h item32 = this.e;
        G.h$d item33 = (G.h$d) item32;
        String text4 = item33.h();
        if (text4 == null) {
            G.h item34 = this.e;
            G.h$d item35 = (G.h$d) item34;
            long value5 = item35.b();
            Long item36 = Long.valueOf(value5);
            view.f("creationTime", item36);
            G.h item37 = this.e;
            G.h$d item38 = (G.h$d) item37;
            long value6 = item38.e();
            Long item39 = Long.valueOf(value6);
            view.f("elapsedTime", item39);
            G.h item40 = this.e;
            G.h$d item41 = (G.h$d) item40;
            com.adguard.filter.NativeFilterRule nativeFilterRule3 = item41.a();
            G.h$i.i(item3, view, "appliedRule", nativeFilterRule3);
            G.h item42 = this.e;
            G.h$d item43 = (G.h$d) item42;
            java.util.EnumSet enumSet3 = item43.g();
            if (enumSet3 != null) {
                java.util.List list3 = f7.q.Z0((Iterable) enumSet3);
                G.h$B$a item44 = G.h$B$a.e;
                view.h("requestBlockedReason", (Iterable) list3, (kotlin.jvm.functions.Function2) item44);
                return;
            }
            return;
        }
        view.e("requestUrl", text4);
        G.h item45 = this.e;
        G.h$d item46 = (G.h$d) item45;
        long value7 = item46.b();
        Long item47 = Long.valueOf(value7);
        view.f("creationTime", item47);
        G.h item48 = this.e;
        G.h$d item49 = (G.h$d) item48;
        long value8 = item49.e();
        Long item50 = Long.valueOf(value8);
        view.f("elapsedTime", item50);
        G.h item51 = this.e;
        G.h$d item52 = (G.h$d) item51;
        com.adguard.filter.NativeFilterRule nativeFilterRule4 = item52.a();
        G.h$i.i(item3, view, "appliedRule", nativeFilterRule4);
        G.h item53 = this.e;
        G.h$d item54 = (G.h$d) item53;
        java.util.EnumSet enumSet4 = item54.g();
        if (enumSet4 != null) {
            java.util.List list4 = f7.q.Z0((Iterable) enumSet4);
            G.h$B$a item55 = G.h$B$a.e;
            view.h("requestBlockedReason", (Iterable) list4, (kotlin.jvm.functions.Function2) item55);
            return;
        }
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
