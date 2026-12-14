package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow$b extends kotlin.jvm.internal.n implements t7.o {
    public FileExportFlow$b(Object object) {
        super(3, object, com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.class, "handleResult", "handleResult(ZLjava/lang/String;Landroid/net/Uri;)V", 0);
    }

    public final void b(boolean flag, String text, android.net.Uri uri) {
        Object object = this.receiver;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = (com.adguard.android.ui.preferences.catalog.flows.FileExportFlow) object;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.i(fileExportFlow, flag, text, uri);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        String text = (String) object2;
        android.net.Uri uri = (android.net.Uri) object3;
        this.b(flag, text, uri);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
