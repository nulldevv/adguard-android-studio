package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$e extends kotlin.jvm.internal.r implements t7.p {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$m$e(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(4);
        this.e = appsManagementFragment;
    }

    public final void a(y4.p dialog, D4.j progress, java.util.List apps, int value) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        kotlin.jvm.internal.p.g((Object) apps, "apps");
        progress.start();
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        m3.N item = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.Q(appsManagementFragment);
        m3.P item2 = item.getBackground();
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e$a item3 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e$a(appsManagementFragment2, apps, progress, dialog, value);
        item2.d((t7.a) item3);
    }

    public Object invoke(Object object, Object object2, Object object3, Object object4) {
        y4.p item = (y4.p) object;
        D4.j item2 = (D4.j) object2;
        java.util.List list = (java.util.List) object3;
        Number number = (Number) object4;
        int value = number.intValue();
        this.a(item, item2, list, value);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
