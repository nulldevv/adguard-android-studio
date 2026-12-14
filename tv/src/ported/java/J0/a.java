package J0;

/** PrivateDnsConflictManagerImpl.kt */
public final class a extends z2.h {
    public static final J0.a$c j;
    public static final java.util.Set k;

    static {
        J0.a$c item = new J0.a$c((kotlin.jvm.internal.h) null);
        j = item;
        o1.p item2 = o1.p.DnsEnabled;
        o1.p item3 = o1.p.RoutingMode;
        o1.p[] array = new o1.p[] {item2, item3};
        java.util.Set set = n6.V.i((Object[]) array);
        k = set;
    }

    public a(z2.l watcher, N0.g protectionManager, S0.a protectionSettingsManager, z2.i presenter, p2.e bus, p2.M threading) {
        super(watcher, (z2.a) protectionManager, (z2.b) protectionSettingsManager, presenter, bus, threading);
        kotlin.jvm.internal.p.f((Object) watcher, "watcher");
        kotlin.jvm.internal.p.f((Object) protectionManager, "protectionManager");
        kotlin.jvm.internal.p.f((Object) protectionSettingsManager, "protectionSettingsManager");
        kotlin.jvm.internal.p.f((Object) presenter, "presenter");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        J0.a$a item = new J0.a$a(this);
        Class type = N0.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        bus.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item);
        J0.a$b item2 = new J0.a$b((Object) this);
        Class type2 = h3.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        bus.c((Object) kClass2, false, false, true, (kotlin.jvm.functions.Function1) item2);
        this.i();
    }

    public static final void j(J0.a item, h3.b item2) {
        item.k(item2);
    }

    public final void k(h3.b item) {
        java.util.Set set = J0.a.k;
        h3.c item2 = item.a();
        boolean flag = n6.q.b0((Iterable) set, (Object) item2);
        if (flag) {
            this.i();
            return;
        }
    }
}
