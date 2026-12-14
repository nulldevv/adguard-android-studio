package P0;

/** PrivateDnsConflictManagerImpl.kt */
public final class a extends w3.h {
    public static final P0.a$c j;
    public static final java.util.Set k;

    static {
        P0.a$c item = new P0.a$c((kotlin.jvm.internal.h) null);
        j = item;
        z1.p item2 = z1.p.DnsEnabled;
        z1.p item3 = z1.p.RoutingMode;
        z1.p[] array = new z1.p[] {item2, item3};
        java.util.Set set = f7.V.i((Object[]) array);
        k = set;
    }

    public a(w3.l watcher, T0.g protectionManager, Y0.c protectionSettingsManager, w3.i presenter, m3.e bus, m3.N threading) {
        super(watcher, (w3.a) protectionManager, (w3.b) protectionSettingsManager, presenter, bus, threading);
        kotlin.jvm.internal.p.g((Object) watcher, "watcher");
        kotlin.jvm.internal.p.g((Object) protectionManager, "protectionManager");
        kotlin.jvm.internal.p.g((Object) protectionSettingsManager, "protectionSettingsManager");
        kotlin.jvm.internal.p.g((Object) presenter, "presenter");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        P0.a$a item = new P0.a$a(this);
        Class type = T0.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        bus.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item);
        P0.a$b item2 = new P0.a$b((Object) this);
        Class type2 = e4.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        bus.b((Object) kClass2, false, false, true, (kotlin.jvm.functions.Function1) item2);
        this.i();
    }

    public static final void j(P0.a item, e4.b item2) {
        item.k(item2);
    }

    public final void k(e4.b item) {
        java.util.Set set = P0.a.k;
        e4.c item2 = item.a();
        boolean flag = f7.q.b0((Iterable) set, (Object) item2);
        if (flag) {
            this.i();
            return;
        }
    }
}
