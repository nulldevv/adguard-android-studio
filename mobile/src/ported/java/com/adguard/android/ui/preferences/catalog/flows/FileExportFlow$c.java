package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow e;

    public FileExportFlow$c(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        super(1);
        this.e = fileExportFlow;
    }

    public Object invoke(Object object) {
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        this.invoke(lifecycleOwner);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = this.e;
            com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d item = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.f(fileExportFlow);
            if (item != null) {
                com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow2 = this.e;
                com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.j(fileExportFlow2, (com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d) null);
                com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow3 = this.e;
                boolean flag = item.b();
                String text = item.a();
                android.net.Uri uri = item.c();
                com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.k(fileExportFlow3, flag, text, uri);
                return;
            }
            return;
        }
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow4 = this.e;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.b(fileExportFlow4);
    }
}
