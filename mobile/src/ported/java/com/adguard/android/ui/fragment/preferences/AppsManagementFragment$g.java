package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final kotlin.jvm.functions.Function1 i;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment j;
    public final int k;

    public AppsManagementFragment$g(C5.a item, kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, int value) {
        super(1);
        this.e = item;
        this.i = function1;
        this.j = appsManagementFragment;
        this.k = value;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        kotlin.jvm.functions.Function1 function1 = this.i;
        Boolean item3 = Boolean.valueOf(flag);
        function1.invoke((Object) item3);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.j;
        I2.k item4 = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.S(appsManagementFragment);
        int value = this.k;
        Integer integer = Integer.valueOf(value);
        java.util.List list = f7.q.e((Object) integer);
        item4.J(list, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
