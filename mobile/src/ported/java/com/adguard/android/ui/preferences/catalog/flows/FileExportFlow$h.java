package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow$h extends kotlin.jvm.internal.r implements t7.a {
    public final android.net.Uri e;
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow i;
    public final String j;
    public final android.view.View k;

    public FileExportFlow$h(android.net.Uri uri, com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow, String text, android.view.View view) {
        super(0);
        this.e = uri;
        this.i = fileExportFlow;
        this.j = text;
        this.k = view;
    }

    public final e7.E a() {
        android.net.Uri uri = this.e;
        if (uri == null) {
            return null;
        }
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = this.i;
        String text = this.j;
        android.view.View view = this.k;
        androidx.fragment.app.Fragment fragment = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.d(fileExportFlow);
        androidx.fragment.app.Fragment fragment2 = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.d(fileExportFlow);
        p2.b item = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.e(fileExportFlow);
        int value = item.i();
        Object[] array = new Object[0];
        String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e(fragment2, value, array, (String) null, 4, (Object) null);
        p2.b item2 = com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.e(fileExportFlow);
        int value2 = item2.h();
        g.h.b(fragment, text, uri, text2, view, value2);
        e7.E item3 = e7.E.a;
        return item3;
    }

    public Object invoke() {
        e7.E item = this.a();
        return item;
    }
}
