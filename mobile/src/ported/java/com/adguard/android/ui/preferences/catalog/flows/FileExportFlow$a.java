package com.adguard.android.ui.preferences.catalog.flows;

/** FileExportFlow.kt */
public final class FileExportFlow$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public FileExportFlow$a(Object object) {
        super(1, object, com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.class, "handleProgress", "handleProgress(I)V", 0);
    }

    public final void b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = (com.adguard.android.ui.preferences.catalog.flows.FileExportFlow) object;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.h(fileExportFlow, value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
