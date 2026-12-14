package G;

/** FilteringLogEvents.kt */
public final class h$i$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$k e;

    static {
        G.h$i$k item = new G.h$i$k();
        e = item;
    }

    public h$i$k() {
        super(1);
    }

    public final G.h$c a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("packageName");
        if (text != null) {
            G.h$i item = G.h.e;
            java.net.InetSocketAddress inetSocketAddress = G.h$i.f(item, view, "destinationAddress");
            String text2 = view.p("domain");
            String text3 = view.p("requestUrl");
            Long item2 = view.a("creationTime");
            if (item2 == null) {
                Long item3 = view.a("elapsedTime");
                if (item3 == null) {
                    H.w$a item4 = H.w.k;
                    Object object = view.q("firewallBlockingStrategy", (X3.a) item4);
                    H.w item5 = (H.w) object;
                    G.h$c item6 = new G.h$c(text, inetSocketAddress, text2, text3, 0L, 0L, item5);
                    return item6;
                }
                long value = item3.longValue();
                H.w$a item7 = H.w.k;
                Object object2 = view.q("firewallBlockingStrategy", (X3.a) item7);
                H.w item8 = (H.w) object2;
                G.h$c item9 = new G.h$c(text, inetSocketAddress, text2, text3, 0L, value, item8);
                return item9;
            }
            long value2 = item2.longValue();
            Long item10 = view.a("elapsedTime");
            if (item10 == null) {
                H.w$a item11 = H.w.k;
                Object object3 = view.q("firewallBlockingStrategy", (X3.a) item11);
                H.w item12 = (H.w) object3;
                G.h$c item13 = new G.h$c(text, inetSocketAddress, text2, text3, value2, 0L, item12);
                return item13;
            }
            long value3 = item10.longValue();
            H.w$a item14 = H.w.k;
            Object object4 = view.q("firewallBlockingStrategy", (X3.a) item14);
            H.w item15 = (H.w) object4;
            G.h$c item16 = new G.h$c(text, inetSocketAddress, text2, text3, value2, value3, item15);
            return item16;
        }
        G.h$i item17 = G.h.e;
        java.net.InetSocketAddress inetSocketAddress2 = G.h$i.f(item17, view, "destinationAddress");
        String text4 = view.p("domain");
        String text5 = view.p("requestUrl");
        Long item18 = view.a("creationTime");
        if (item18 == null) {
            Long item19 = view.a("elapsedTime");
            if (item19 == null) {
                H.w$a item20 = H.w.k;
                Object object5 = view.q("firewallBlockingStrategy", (X3.a) item20);
                H.w item21 = (H.w) object5;
                G.h$c item22 = new G.h$c("", inetSocketAddress2, text4, text5, 0L, 0L, item21);
                return item22;
            }
            long value4 = item19.longValue();
            H.w$a item23 = H.w.k;
            Object object6 = view.q("firewallBlockingStrategy", (X3.a) item23);
            H.w item24 = (H.w) object6;
            G.h$c item25 = new G.h$c("", inetSocketAddress2, text4, text5, 0L, value4, item24);
            return item25;
        }
        long value5 = item18.longValue();
        Long item26 = view.a("elapsedTime");
        if (item26 == null) {
            H.w$a item27 = H.w.k;
            Object object7 = view.q("firewallBlockingStrategy", (X3.a) item27);
            H.w item28 = (H.w) object7;
            G.h$c item29 = new G.h$c("", inetSocketAddress2, text4, text5, value5, 0L, item28);
            return item29;
        }
        long value6 = item26.longValue();
        H.w$a item30 = H.w.k;
        Object object8 = view.q("firewallBlockingStrategy", (X3.a) item30);
        H.w item31 = (H.w) object8;
        G.h$c item32 = new G.h$c("", inetSocketAddress2, text4, text5, value5, value6, item31);
        return item32;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$c item2 = this.a(item);
        return item2;
    }
}
