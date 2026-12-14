package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;
    public final boolean i;

    public AppsManagementFragment$m(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, boolean flag) {
        super(1);
        this.e = appsManagementFragment;
        this.i = flag;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        int value3 = item.e();
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        java.util.List list = f7.q.m();
        java.util.List list2 = f7.q.m();
        java.util.List list3 = f7.q.m();
        java.util.List list4 = f7.q.m();
        I2.k$f item3 = new I2.k$f(list, list2, list3, list4, false);
        item2.e = item3;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e item4 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e(appsManagementFragment);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment2 = this.e;
        boolean flag = this.i;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a item5 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a(item2, appsManagementFragment2, flag, value2, value);
        item.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b item6 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b((t7.p) item4, item2, appsManagementFragment3);
        item.a(value, "Ad Blocking: enable for all apps (free version)", (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c item7 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c((t7.p) item4, item2, value3);
        item.a(value2, "Ad Blocking: enable for all apps, act 1", (kotlin.jvm.functions.Function1) item7);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment4 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d item8 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d(item2, appsManagementFragment4, (t7.p) item4, value2);
        item.a(value3, "Ad Blocking: enable for all apps, act 2", (kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
