package E;

/** FilteringLogEvents.kt */
public final class h$i$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$m e;

    static {
        E.h$i$m item = new E.h$i$m();
        e = item;
    }

    public h$i$m() {
        super(1);
    }

    public final E.h$f a(f3.a view) {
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
                    E.h$f item4 = new E.h$f(text, inetSocketAddress, text2, text3, 0L, 0L);
                    return item4;
                }
                long value = item3.longValue();
                E.h$f item5 = new E.h$f(text, inetSocketAddress, text2, text3, 0L, value);
                return item5;
            }
            long value2 = item2.longValue();
            Long item6 = view.a("elapsedTime");
            if (item6 == null) {
                E.h$f item7 = new E.h$f(text, inetSocketAddress, text2, text3, value2, 0L);
                return item7;
            }
            long value3 = item6.longValue();
            E.h$f item8 = new E.h$f(text, inetSocketAddress, text2, text3, value2, value3);
            return item8;
        }
        E.h$i item9 = E.h.e;
        java.net.InetSocketAddress inetSocketAddress2 = E.h$i.f(item9, view, "destinationAddress");
        String text4 = view.o("domain");
        String text5 = view.o("requestUrl");
        Long item10 = view.a("creationTime");
        if (item10 == null) {
            Long item11 = view.a("elapsedTime");
            if (item11 == null) {
                E.h$f item12 = new E.h$f("", inetSocketAddress2, text4, text5, 0L, 0L);
                return item12;
            }
            long value4 = item11.longValue();
            E.h$f item13 = new E.h$f("", inetSocketAddress2, text4, text5, 0L, value4);
            return item13;
        }
        long value5 = item10.longValue();
        Long item14 = view.a("elapsedTime");
        if (item14 == null) {
            E.h$f item15 = new E.h$f("", inetSocketAddress2, text4, text5, value5, 0L);
            return item15;
        }
        long value6 = item14.longValue();
        E.h$f item16 = new E.h$f("", inetSocketAddress2, text4, text5, value5, value6);
        return item16;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.h$f item2 = this.a(item);
        return item2;
    }
}
