package R1;

/** SymbioteCommander.kt */
public final class e extends Q3.b {
    public final S1.f c;
    public final R1.c d;
    public final R1.d e;

    public e(B0.c notificationManager, F.x firewallManager, R1.b localeAssistant, p2.e bus, S1.a themeResolver) {
        super();
        kotlin.jvm.internal.p.f((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.f((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.f((Object) localeAssistant, "localeAssistant");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) themeResolver, "themeResolver");
        S1.f item = new S1.f(bus, themeResolver);
        this.c = item;
        R1.c item2 = new R1.c(localeAssistant);
        this.d = item2;
        R1.d item3 = new R1.d(notificationManager, firewallManager);
        this.e = item3;
        R1.f item4 = new R1.f(false, false, false, 7, (kotlin.jvm.internal.h) null);
        this.k(item4);
    }

    public Q3.b j(Q3.f item) {
        R1.e item2 = this.l(item);
        return item2;
    }

    public final void k(R1.f item) {
        this.h((Q3.f) item);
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
                R1.d item2 = this.e;
                arrayList.add((Object) item2);
                this.i((java.util.List) arrayList);
                return;
            }
            R1.c item3 = this.d;
            arrayList.add((Object) item3);
            boolean flag4 = item.b();
            if (!flag4) {
                this.i((java.util.List) arrayList);
                return;
            }
            R1.d item4 = this.e;
            arrayList.add((Object) item4);
            this.i((java.util.List) arrayList);
            return;
        }
        S1.f item5 = this.c;
        arrayList.add((Object) item5);
        boolean flag5 = item.a();
        if (!flag5) {
            boolean flag6 = item.b();
            if (!flag6) {
                this.i((java.util.List) arrayList);
                return;
            }
            R1.d item6 = this.e;
            arrayList.add((Object) item6);
            this.i((java.util.List) arrayList);
            return;
        }
        R1.c item7 = this.d;
        arrayList.add((Object) item7);
        boolean flag7 = item.b();
        if (!flag7) {
            this.i((java.util.List) arrayList);
            return;
        }
        R1.d item8 = this.e;
        arrayList.add((Object) item8);
        this.i((java.util.List) arrayList);
    }

    public R1.e l(Q3.f configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        boolean flag = configuration instanceof R1.f;
        if (!flag) {
            if (0 != 0) {
                super.j(configuration);
                this.k((R1.f) null);
                return this;
            }
            return this;
        }
        R1.f item = (R1.f) configuration;
        if (item != null) {
            super.j(configuration);
            this.k(item);
            return this;
        }
        return this;
    }
}
