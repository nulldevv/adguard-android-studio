package E;

/** FilteringLogEvents.kt */
public final class h$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E.h e;

    public h$B(E.h item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        E.h item = this.e;
        E.h$d item2 = (E.h$d) item;
        String text = item2.f();
        view.b("packageName", text);
        E.h$i item3 = E.h.e;
        E.h item4 = this.e;
        E.h$d item5 = (E.h$d) item4;
        java.net.InetSocketAddress inetSocketAddress = item5.c();
        E.h$i.k(item3, view, "destinationAddress", inetSocketAddress);
        E.h item6 = this.e;
        E.h$d item7 = (E.h$d) item6;
        String text2 = item7.d();
        if (text2 == null) {
            E.h item8 = this.e;
            E.h$d item9 = (E.h$d) item8;
            String text3 = item9.h();
            if (text3 == null) {
                E.h item10 = this.e;
                E.h$d item11 = (E.h$d) item10;
                long value = item11.b();
                Long item12 = Long.valueOf(value);
                view.c("creationTime", item12);
                E.h item13 = this.e;
                E.h$d item14 = (E.h$d) item13;
                long value2 = item14.e();
                Long item15 = Long.valueOf(value2);
                view.c("elapsedTime", item15);
                E.h item16 = this.e;
                E.h$d item17 = (E.h$d) item16;
                com.adguard.filter.NativeFilterRule nativeFilterRule = item17.a();
                E.h$i.i(item3, view, "appliedRule", nativeFilterRule);
                E.h item18 = this.e;
                E.h$d item19 = (E.h$d) item18;
                java.util.EnumSet enumSet = item19.g();
                if (enumSet != null) {
                    java.util.List list = n6.q.Z0((Iterable) enumSet);
                    E.h$B$a item20 = E.h$B$a.e;
                    view.e("requestBlockedReason", (Iterable) list, (kotlin.jvm.functions.Function2) item20);
                    return;
                }
                return;
            }
            view.b("requestUrl", text3);
            E.h item21 = this.e;
            E.h$d item22 = (E.h$d) item21;
            long value3 = item22.b();
            Long item23 = Long.valueOf(value3);
            view.c("creationTime", item23);
            E.h item24 = this.e;
            E.h$d item25 = (E.h$d) item24;
            long value4 = item25.e();
            Long item26 = Long.valueOf(value4);
            view.c("elapsedTime", item26);
            E.h item27 = this.e;
            E.h$d item28 = (E.h$d) item27;
            com.adguard.filter.NativeFilterRule nativeFilterRule2 = item28.a();
            E.h$i.i(item3, view, "appliedRule", nativeFilterRule2);
            E.h item29 = this.e;
            E.h$d item30 = (E.h$d) item29;
            java.util.EnumSet enumSet2 = item30.g();
            if (enumSet2 != null) {
                java.util.List list2 = n6.q.Z0((Iterable) enumSet2);
                E.h$B$a item31 = E.h$B$a.e;
                view.e("requestBlockedReason", (Iterable) list2, (kotlin.jvm.functions.Function2) item31);
                return;
            }
            return;
        }
        view.b("domain", text2);
        E.h item32 = this.e;
        E.h$d item33 = (E.h$d) item32;
        String text4 = item33.h();
        if (text4 == null) {
            E.h item34 = this.e;
            E.h$d item35 = (E.h$d) item34;
            long value5 = item35.b();
            Long item36 = Long.valueOf(value5);
            view.c("creationTime", item36);
            E.h item37 = this.e;
            E.h$d item38 = (E.h$d) item37;
            long value6 = item38.e();
            Long item39 = Long.valueOf(value6);
            view.c("elapsedTime", item39);
            E.h item40 = this.e;
            E.h$d item41 = (E.h$d) item40;
            com.adguard.filter.NativeFilterRule nativeFilterRule3 = item41.a();
            E.h$i.i(item3, view, "appliedRule", nativeFilterRule3);
            E.h item42 = this.e;
            E.h$d item43 = (E.h$d) item42;
            java.util.EnumSet enumSet3 = item43.g();
            if (enumSet3 != null) {
                java.util.List list3 = n6.q.Z0((Iterable) enumSet3);
                E.h$B$a item44 = E.h$B$a.e;
                view.e("requestBlockedReason", (Iterable) list3, (kotlin.jvm.functions.Function2) item44);
                return;
            }
            return;
        }
        view.b("requestUrl", text4);
        E.h item45 = this.e;
        E.h$d item46 = (E.h$d) item45;
        long value7 = item46.b();
        Long item47 = Long.valueOf(value7);
        view.c("creationTime", item47);
        E.h item48 = this.e;
        E.h$d item49 = (E.h$d) item48;
        long value8 = item49.e();
        Long item50 = Long.valueOf(value8);
        view.c("elapsedTime", item50);
        E.h item51 = this.e;
        E.h$d item52 = (E.h$d) item51;
        com.adguard.filter.NativeFilterRule nativeFilterRule4 = item52.a();
        E.h$i.i(item3, view, "appliedRule", nativeFilterRule4);
        E.h item53 = this.e;
        E.h$d item54 = (E.h$d) item53;
        java.util.EnumSet enumSet4 = item54.g();
        if (enumSet4 != null) {
            java.util.List list4 = n6.q.Z0((Iterable) enumSet4);
            E.h$B$a item55 = E.h$B$a.e;
            view.e("requestBlockedReason", (Iterable) list4, (kotlin.jvm.functions.Function2) item55);
            return;
        }
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
