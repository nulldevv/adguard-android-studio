package w3;

/** PrivateDnsConflictManagerImpl.kt */
public class h implements w3.f {
    public static final w3.h$c h;
    public static final C3.n i;
    public final w3.l a;
    public final w3.a b;
    public final w3.b c;
    public final w3.i d;
    public final m3.e e;
    public final kotlin.jvm.functions.Function1 f;
    public w3.c g;

    static {
        w3.h$c item = new w3.h$c((kotlin.jvm.internal.h) null);
        h = item;
        C3.q item2 = C3.q.a;
        Class type = w3.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        i = item3;
    }

    public h(w3.l item, w3.a item2, w3.b item3, w3.i item4, m3.e item5, kotlin.jvm.functions.Function1 function1) {
        this.a = item;
        this.b = item2;
        this.c = item3;
        this.d = item4;
        this.e = item5;
        this.f = function1;
        w3.g item6 = new w3.g(this);
        item.a((w3.k) item6);
        C3.n item7 = w3.h.i;
        item7.info("Private DNS conflict manager is initialized");
    }

    public h(w3.l watcher, w3.a dnsProtectionStateProvider, w3.b routingProvider, w3.i presenter, m3.e bus, m3.N threading) {
        this(watcher, dnsProtectionStateProvider, routingProvider, presenter, bus, (kotlin.jvm.functions.Function1) new w3.h$a((Object) threading.b("private-dns-conflict-manager")));
        kotlin.jvm.internal.p.g((Object) watcher, "watcher");
        kotlin.jvm.internal.p.g((Object) dnsProtectionStateProvider, "dnsProtectionStateProvider");
        kotlin.jvm.internal.p.g((Object) routingProvider, "routingProvider");
        kotlin.jvm.internal.p.g((Object) presenter, "presenter");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
    }

    public static void b(w3.h item, w3.j item2) {
        w3.h.c(item, item2);
    }

    public static final void c(w3.h item, w3.j state) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.functions.Function1 function1 = item.f;
        w3.h$b item2 = new w3.h$b(item, state);
        function1.invoke((Object) item2);
    }

    public static final void d(w3.h item, w3.c item2) {
        item.g(item2);
    }

    public static final w3.c e(w3.h item, w3.j item2, boolean flag) {
        return item.h(item2, flag);
    }

    public static final w3.l f(w3.h item) {
        return item.a;
    }

    public final w3.c a(boolean flag) {
        w3.l item = this.a;
        w3.j item2 = item.getState();
        return this.h(item2, flag);
    }

    public final void g(w3.c item) {
        w3.c item2 = this.g;
        if (item2 == null) {
            this.g = item;
            C3.n item3 = w3.h.i;
            String text = item.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("New Private DNS conflict state: \'");
            stringBuilder.append(text);
            stringBuilder.append("\'");
            String text2 = stringBuilder.toString();
            item3.debug(text2);
            m3.e item4 = this.e;
            w3.e item5 = new w3.e(item);
            Class type = w3.e.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item4.a((Object) kClass, (Object) item5);
            boolean flag = item instanceof w3.c$c;
            if (!flag) {
                boolean flag2 = item instanceof w3.c$b;
                if (!flag2) {
                    return;
                }
                w3.i item6 = this.d;
                item6.a(item);
                return;
            }
            w3.i item7 = this.d;
            item7.dismiss();
            return;
        }
        boolean flag3 = item2.a(item);
        if (flag3 != true) {
            this.g = item;
            C3.n item8 = w3.h.i;
            String text3 = item.getMessage();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("New Private DNS conflict state: \'");
            stringBuilder2.append(text3);
            stringBuilder2.append("\'");
            String text4 = stringBuilder2.toString();
            item8.debug(text4);
            m3.e item9 = this.e;
            w3.e item10 = new w3.e(item);
            Class type2 = w3.e.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item9.a((Object) kClass2, (Object) item10);
            boolean flag4 = item instanceof w3.c$c;
            if (!flag4) {
                boolean flag5 = item instanceof w3.c$b;
                if (!flag5) {
                    return;
                }
                w3.i item11 = this.d;
                item11.a(item);
                return;
            }
            w3.i item12 = this.d;
            item12.dismiss();
            return;
        }
    }

    public final w3.c h(w3.j item, boolean flag) {
        w3.d item2 = w3.d.a;
        w3.a item3 = this.b;
        boolean flag2 = item3.b();
        w3.b item4 = this.c;
        boolean flag3 = item4.s0();
        return item2.a(item, flag2, flag3, flag);
    }

    public final void i() {
        kotlin.jvm.functions.Function1 function1 = this.f;
        w3.h$d item = new w3.h$d(this);
        function1.invoke((Object) item);
    }
}
