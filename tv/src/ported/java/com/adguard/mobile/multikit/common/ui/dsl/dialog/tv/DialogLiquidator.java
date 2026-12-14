package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** DialogLiquidator.kt */
public final class DialogLiquidator implements androidx.lifecycle.LifecycleEventObserver {
    public final G3.c e;

    public DialogLiquidator(G3.c dialog) {
        kotlin.jvm.internal.p.f((Object) dialog, "dialog");
        this.e = dialog;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) event, "event");
        int[] array = com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator$a.a;
        int value = ((Enum) event).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            return;
        }
        G3.c item = this.e;
        item.dismiss();
    }
}
