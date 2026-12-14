package G;

/** FilteringLogEvents.kt */
public final class h$i$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$m e;

    static {
        G.h$i$m item = new G.h$i$m();
        e = item;
    }

    public h$i$m() {
        super(1);
    }

    public final G.h$f a(c4.a view) {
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
                    G.h$f item4 = new G.h$f(text, inetSocketAddress, text2, text3, 0L, 0L);
                    return item4;
                }
                long value = item3.longValue();
                G.h$f item5 = new G.h$f(text, inetSocketAddress, text2, text3, 0L, value);
                return item5;
            }
            long value2 = item2.longValue();
            Long item6 = view.a("elapsedTime");
            if (item6 == null) {
                G.h$f item7 = new G.h$f(text, inetSocketAddress, text2, text3, value2, 0L);
                return item7;
            }
            long value3 = item6.longValue();
            G.h$f item8 = new G.h$f(text, inetSocketAddress, text2, text3, value2, value3);
            return item8;
        }
        G.h$i item9 = G.h.e;
        java.net.InetSocketAddress inetSocketAddress2 = G.h$i.f(item9, view, "destinationAddress");
        String text4 = view.p("domain");
        String text5 = view.p("requestUrl");
        Long item10 = view.a("creationTime");
        if (item10 == null) {
            Long item11 = view.a("elapsedTime");
            if (item11 == null) {
                G.h$f item12 = new G.h$f("", inetSocketAddress2, text4, text5, 0L, 0L);
                return item12;
            }
            long value4 = item11.longValue();
            G.h$f item13 = new G.h$f("", inetSocketAddress2, text4, text5, 0L, value4);
            return item13;
        }
        long value5 = item10.longValue();
        Long item14 = view.a("elapsedTime");
        if (item14 == null) {
            G.h$f item15 = new G.h$f("", inetSocketAddress2, text4, text5, value5, 0L);
            return item15;
        }
        long value6 = item14.longValue();
        G.h$f item16 = new G.h$f("", inetSocketAddress2, text4, text5, value5, value6);
        return item16;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.h$f item2 = this.a(item);
        return item2;
    }
}
