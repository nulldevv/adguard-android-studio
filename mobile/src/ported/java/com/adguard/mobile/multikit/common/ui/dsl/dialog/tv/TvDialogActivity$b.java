package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogActivity.kt */
public final class TvDialogActivity$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity e;

    public TvDialogActivity$b(com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity) {
        super(1);
        this.e = tvDialogActivity;
    }

    public final void a(androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "$this$addCallback");
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity = this.e;
        tvDialogActivity.a();
    }

    public Object invoke(Object object) {
        androidx.activity.OnBackPressedCallback onBackPressedCallback = (androidx.activity.OnBackPressedCallback) object;
        this.a(onBackPressedCallback);
        e7.E item = e7.E.a;
        return item;
    }
}
