package p2;

/** SettingFlowsImpl.kt */
public final class d implements p2.c {
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow a;
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow b;
    public final o2.b c;

    public d(androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.p.g((Object) fragment, "fragment");
        p2.b$a item = p2.b$a.i;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow(fragment, (p2.b) item);
        this.a = fileExportFlow;
        p2.b$b item2 = p2.b$b.i;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow2 = new com.adguard.android.ui.preferences.catalog.flows.FileExportFlow(fragment, (p2.b) item2);
        this.b = fileExportFlow2;
        o2.b item3 = new o2.b();
        this.c = item3;
    }

    public o2.b a() {
        return this.c;
    }

    public com.adguard.android.ui.preferences.catalog.flows.FileExportFlow b() {
        return this.a;
    }

    public com.adguard.android.ui.preferences.catalog.flows.FileExportFlow c() {
        return this.b;
    }
}
