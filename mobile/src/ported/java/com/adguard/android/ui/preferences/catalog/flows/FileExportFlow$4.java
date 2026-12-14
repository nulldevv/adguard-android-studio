package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow$4 implements androidx.lifecycle.DefaultLifecycleObserver {
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow e;

    public FileExportFlow$4(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        this.e = fileExportFlow;
    }

    public void onDestroy(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = this.e;
        m3.e item = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.c(fileExportFlow);
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow2 = this.e;
        java.util.ArrayList arrayList = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.g(fileExportFlow2);
        m3.e$a.c(item, (java.util.List) arrayList, false, 2, (Object) null);
    }
}
