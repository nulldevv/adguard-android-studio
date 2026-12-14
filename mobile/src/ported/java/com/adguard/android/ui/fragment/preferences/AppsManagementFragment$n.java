package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$n(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = appsManagementFragment;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        java.util.List list = f7.q.m();
        java.util.List list2 = f7.q.m();
        java.util.List list3 = f7.q.m();
        java.util.List list4 = f7.q.m();
        I2.k$g item3 = new I2.k$g(list, list2, list3, list4, false);
        item2.e = item3;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$a item4 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$a(item2, appsManagementFragment, value);
        item.j((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d item5 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d(appsManagementFragment2);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b item6 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b((t7.p) item5, item2, value2);
        item.a(value, "Filter Traffic: enable for all apps with unsafe and safe routing, act 1", (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c item7 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c(item2, appsManagementFragment3, (t7.p) item5, value);
        item.a(value2, "Filter Traffic: enable for all apps, act 2", (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
