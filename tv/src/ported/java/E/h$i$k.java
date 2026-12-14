package E;

/** FilteringLogEvents.kt */
public final class h$i$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$k e;

    static {
        E.h$i$k item = new E.h$i$k();
        e = item;
    }

    public h$i$k() {
        super(1);
    }

    public final E.h$c a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("packageName");
        if (text != null) {
            E.h$i item = E.h.e;
            java.net.InetSocketAddress inetSocketAddress = E.h$i.f(item, view, "destinationAddress");
            String text2 = view.o("domain");
            String text3 = view.o("requestUrl");
            Long item2 = view.a("creationTime");
            if (item2 == null) {
                Long item3 = view.a("elapsedTime");
                if (item3 == null) {
                    F.w$a item4 = F.w.k;
                    Object object = view.p("firewallBlockingStrategy", (a3.a) item4);
                    F.w item5 = (F.w) object;
                    E.h$c item6 = new E.h$c(text, inetSocketAddress, text2, text3, 0L, 0L, item5);
                    return item6;
                }
                long value = item3.longValue();
                F.w$a item7 = F.w.k;
                Object object2 = view.p("firewallBlockingStrategy", (a3.a) item7);
                F.w item8 = (F.w) object2;
                E.h$c item9 = new E.h$c(text, inetSocketAddress, text2, text3, 0L, value, item8);
                return item9;
            }
            long value2 = item2.longValue();
            Long item10 = view.a("elapsedTime");
            if (item10 == null) {
                F.w$a item11 = F.w.k;
                Object object3 = view.p("firewallBlockingStrategy", (a3.a) item11);
                F.w item12 = (F.w) object3;
                E.h$c item13 = new E.h$c(text, inetSocketAddress, text2, text3, value2, 0L, item12);
                return item13;
            }
            long value3 = item10.longValue();
            F.w$a item14 = F.w.k;
            Object object4 = view.p("firewallBlockingStrategy", (a3.a) item14);
            F.w item15 = (F.w) object4;
            E.h$c item16 = new E.h$c(text, inetSocketAddress, text2, text3, value2, value3, item15);
            return item16;
        }
        E.h$i item17 = E.h.e;
        java.net.InetSocketAddress inetSocketAddress2 = E.h$i.f(item17, view, "destinationAddress");
        String text4 = view.o("domain");
        String text5 = view.o("requestUrl");
        Long item18 = view.a("creationTime");
        if (item18 == null) {
            Long item19 = view.a("elapsedTime");
            if (item19 == null) {
                F.w$a item20 = F.w.k;
                Object object5 = view.p("firewallBlockingStrategy", (a3.a) item20);
                F.w item21 = (F.w) object5;
                E.h$c item22 = new E.h$c("", inetSocketAddress2, text4, text5, 0L, 0L, item21);
                return item22;
            }
            long value4 = item19.longValue();
            F.w$a item23 = F.w.k;
            Object object6 = view.p("firewallBlockingStrategy", (a3.a) item23);
            F.w item24 = (F.w) object6;
            E.h$c item25 = new E.h$c("", inetSocketAddress2, text4, text5, 0L, value4, item24);
            return item25;
        }
        long value5 = item18.longValue();
        Long item26 = view.a("elapsedTime");
        if (item26 == null) {
            F.w$a item27 = F.w.k;
            Object object7 = view.p("firewallBlockingStrategy", (a3.a) item27);
            F.w item28 = (F.w) object7;
            E.h$c item29 = new E.h$c("", inetSocketAddress2, text4, text5, value5, 0L, item28);
            return item29;
        }
        long value6 = item26.longValue();
        F.w$a item30 = F.w.k;
        Object object8 = view.p("firewallBlockingStrategy", (a3.a) item30);
        F.w item31 = (F.w) object8;
        E.h$c item32 = new E.h$c("", inetSocketAddress2, text4, text5, value5, value6, item31);
        return item32;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$c item2 = this.a(item);
        return item2;
    }
}
