package com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt */
public final class PrivateBrowserActivity$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.PrivateBrowserActivity e;

    public PrivateBrowserActivity$d(com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity) {
        super(1);
        this.e = privateBrowserActivity;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        com.adguard.android.ui.viewmodel.browser.a item = (com.adguard.android.ui.viewmodel.browser.a) object;
        C3.a item2 = com.adguard.android.ui.activity.PrivateBrowserActivity.M();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received configuration: ");
        stringBuilder.append((Object) item);
        String text = stringBuilder.toString();
        item2.debug(text);
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity = this.e;
        com.adguard.android.ui.viewmodel.browser.a item3 = com.adguard.android.ui.activity.PrivateBrowserActivity.N(privateBrowserActivity);
        if (item != item3) {
            com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity2 = this.e;
            com.adguard.android.ui.activity.PrivateBrowserActivity.S(privateBrowserActivity2, item);
            com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity3 = this.e;
            com.adguard.android.ui.activity.PrivateBrowserActivity.Q(privateBrowserActivity3, item);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
