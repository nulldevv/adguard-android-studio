package com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** AbstractDialogActivity.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a e;

    public a$b(com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item) {
        super(1);
        this.e = item;
    }

    public final void a(androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "$this$addCallback");
        com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item = this.e;
        android.view.ViewGroup viewGroup = item.r;
        if (viewGroup == null) {
            item.dismiss();
            return;
        }
        item.X();
    }

    public Object invoke(Object object) {
        androidx.activity.OnBackPressedCallback onBackPressedCallback = (androidx.activity.OnBackPressedCallback) object;
        this.a(onBackPressedCallback);
        e7.E item = e7.E.a;
        return item;
    }
}
