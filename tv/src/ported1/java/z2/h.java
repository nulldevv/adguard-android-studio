package z2;

/** PrivateDnsConflictManagerImpl.kt */
public class h implements z2.f {
    public static final z2.h$c h;
    public static final F2.n i;
    public final z2.l a;
    public final z2.a b;
    public final z2.b c;
    public final z2.i d;
    public final p2.e e;
    public final kotlin.jvm.functions.Function1 f;
    public z2.c g;

    static {
        z2.h$c item = new z2.h$c((kotlin.jvm.internal.h) null);
        h = item;
        F2.q item2 = F2.q.a;
        Class type = z2.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        i = item3;
    }

    public h(z2.l item, z2.a item2, z2.b item3, z2.i item4, p2.e item5, kotlin.jvm.functions.Function1 function1) {
        this.a = item;
        this.b = item2;
        this.c = item3;
        this.d = item4;
        this.e = item5;
        this.f = function1;
        z2.g item6 = new z2.g(this);
        item.a((z2.k) item6);
        F2.n item7 = z2.h.i;
        item7.info("Private DNS conflict manager is initialized");
    }

    public h(z2.l watcher, z2.a dnsProtectionStateProvider, z2.b routingProvider, z2.i presenter, p2.e bus, p2.M threading) {
        this(watcher, dnsProtectionStateProvider, routingProvider, presenter, bus, (kotlin.jvm.functions.Function1) new z2.h$a((Object) threading.b("private-dns-conflict-manager")));
        kotlin.jvm.internal.p.f((Object) watcher, "watcher");
        kotlin.jvm.internal.p.f((Object) dnsProtectionStateProvider, "dnsProtectionStateProvider");
        kotlin.jvm.internal.p.f((Object) routingProvider, "routingProvider");
        kotlin.jvm.internal.p.f((Object) presenter, "presenter");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
    }

    public static void b(z2.h item, z2.j item2) {
        z2.h.c(item, item2);
    }

    public static final void c(z2.h item, z2.j state) {
        kotlin.jvm.internal.p.f((Object) item, "this$0");
        kotlin.jvm.internal.p.f((Object) state, "state");
        kotlin.jvm.functions.Function1 function1 = item.f;
        z2.h$b item2 = new z2.h$b(item, state);
        function1.invoke((Object) item2);
    }

    public static final void d(z2.h item, z2.c item2) {
        item.g(item2);
    }

    public static final z2.c e(z2.h item, z2.j item2, boolean flag) {
        return item.h(item2, flag);
    }

    public static final z2.l f(z2.h item) {
        return item.a;
    }

    public final z2.c a(boolean flag) {
        z2.l item = this.a;
        z2.j item2 = item.getState();
        return this.h(item2, flag);
    }

    public final void g(z2.c item) {
        z2.c item2 = this.g;
        if (item2 == null) {
            this.g = item;
            F2.n item3 = z2.h.i;
            String text = item.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("New Private DNS conflict state: \'");
            stringBuilder.append(text);
            stringBuilder.append("\'");
            String text2 = stringBuilder.toString();
            item3.debug(text2);
            p2.e item4 = this.e;
            z2.e item5 = new z2.e(item);
            Class type = z2.e.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
            item4.b((Object) kClass, (Object) item5);
            boolean flag = item instanceof z2.c$c;
            if (!flag) {
                boolean flag2 = item instanceof z2.c$b;
                if (!flag2) {
                    return;
                }
                z2.i item6 = this.d;
                item6.a(item);
                return;
            }
            z2.i item7 = this.d;
            item7.dismiss();
            return;
        }
        boolean flag3 = item2.a(item);
        if (flag3 != true) {
            this.g = item;
            F2.n item8 = z2.h.i;
            String text3 = item.getMessage();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("New Private DNS conflict state: \'");
            stringBuilder2.append(text3);
            stringBuilder2.append("\'");
            String text4 = stringBuilder2.toString();
            item8.debug(text4);
            p2.e item9 = this.e;
            z2.e item10 = new z2.e(item);
            Class type2 = z2.e.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item9.b((Object) kClass2, (Object) item10);
            boolean flag4 = item instanceof z2.c$c;
            if (!flag4) {
                boolean flag5 = item instanceof z2.c$b;
                if (!flag5) {
                    return;
                }
                z2.i item11 = this.d;
                item11.a(item);
                return;
            }
            z2.i item12 = this.d;
            item12.dismiss();
            return;
        }
    }

    public final z2.c h(z2.j item, boolean flag) {
        z2.d item2 = z2.d.a;
        z2.a item3 = this.b;
        boolean flag2 = item3.a();
        z2.b item4 = this.c;
        boolean flag3 = item4.z0();
        return item2.a(item, flag2, flag3, flag);
    }

    public final void i() {
        kotlin.jvm.functions.Function1 function1 = this.f;
        z2.h$d item = new z2.h$d(this);
        function1.invoke((Object) item);
    }
}
