package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.a0$u e;

    static {
        o2.a0$u item = new o2.a0$u();
        e = item;
    }

    public a0$u() {
        super(2);
    }

    public final void a(o2.z0 host, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 1>");
        p2.c item = host.a();
        if (item == null) {
            if (0 != 0) {
                return;
            }
            o2.C0 item2 = o2.C0.a;
            o2.B0 item3 = item2.k();
            host.f(item3);
            return;
        }
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = item.b();
        if (fileExportFlow == null) {
            if (0 != 0) {
                return;
            }
            o2.C0 item4 = o2.C0.a;
            o2.B0 item5 = item4.k();
            host.f(item5);
            return;
        }
        fileExportFlow.u();
        e7.E item6 = e7.E.a;
        if (item6 != null) {
            return;
        }
        o2.C0 item7 = o2.C0.a;
        o2.B0 item8 = item7.k();
        host.f(item8);
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
