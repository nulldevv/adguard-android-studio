package com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt */
public final class PrivateBrowserActivity$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.PrivateBrowserActivity e;

    public PrivateBrowserActivity$c(com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity) {
        super(1);
        this.e = privateBrowserActivity;
    }

    public final void a(androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "$this$addCallback");
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity = this.e;
        com.adguard.android.ui.activity.PrivateBrowserActivity.O(privateBrowserActivity);
    }

    public Object invoke(Object object) {
        androidx.activity.OnBackPressedCallback onBackPressedCallback = (androidx.activity.OnBackPressedCallback) object;
        this.a(onBackPressedCallback);
        e7.E item = e7.E.a;
        return item;
    }
}
