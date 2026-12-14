package C2;

/** SymbioteCommander.kt */
public final class f extends T4.b {
    public final D2.j c;
    public final C2.d d;
    public final C2.e e;

    public f(G0.c notificationManager, H.x firewallManager, C2.c localeAssistant, m3.e bus, D2.a themeResolver) {
        super();
        kotlin.jvm.internal.p.g((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.g((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.g((Object) localeAssistant, "localeAssistant");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) themeResolver, "themeResolver");
        D2.j item = new D2.j(bus, themeResolver);
        this.c = item;
        C2.d item2 = new C2.d(localeAssistant);
        this.d = item2;
        C2.e item3 = new C2.e(notificationManager, firewallManager);
        this.e = item3;
        C2.g item4 = new C2.g(false, false, false, 7, (kotlin.jvm.internal.h) null);
        this.k(item4);
    }

    public T4.b j(T4.f item) {
        C2.f item2 = this.l(item);
        return item2;
    }

    public final void k(C2.g item) {
        this.h((T4.f) item);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        boolean flag = item.c();
        if (!flag) {
            boolean flag2 = item.a();
            if (!flag2) {
                boolean flag3 = item.b();
                if (!flag3) {
                    this.i((java.util.List) arrayList);
                    return;
                }
                C2.e item2 = this.e;
                arrayList.add((Object) item2);
                this.i((java.util.List) arrayList);
                return;
            }
            C2.d item3 = this.d;
            arrayList.add((Object) item3);
            boolean flag4 = item.b();
            if (!flag4) {
                this.i((java.util.List) arrayList);
                return;
            }
            C2.e item4 = this.e;
            arrayList.add((Object) item4);
            this.i((java.util.List) arrayList);
            return;
        }
        D2.j item5 = this.c;
        arrayList.add((Object) item5);
        boolean flag5 = item.a();
        if (!flag5) {
            boolean flag6 = item.b();
            if (!flag6) {
                this.i((java.util.List) arrayList);
                return;
            }
            C2.e item6 = this.e;
            arrayList.add((Object) item6);
            this.i((java.util.List) arrayList);
            return;
        }
        C2.d item7 = this.d;
        arrayList.add((Object) item7);
        boolean flag7 = item.b();
        if (!flag7) {
            this.i((java.util.List) arrayList);
            return;
        }
        C2.e item8 = this.e;
        arrayList.add((Object) item8);
        this.i((java.util.List) arrayList);
    }

    public C2.f l(T4.f configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        boolean flag = configuration instanceof C2.g;
        if (!flag) {
            if (0 != 0) {
                super.j(configuration);
                this.k((C2.g) null);
                return this;
            }
            return this;
        }
        C2.g item = (C2.g) configuration;
        if (item != null) {
            super.j(configuration);
            this.k(item);
            return this;
        }
        return this;
    }
}
