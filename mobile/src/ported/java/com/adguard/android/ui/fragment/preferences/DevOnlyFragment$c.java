package com.adguard.android.ui.fragment.preferences;

/** DevOnlyFragment.kt */
public final class DevOnlyFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DevOnlyFragment e;

    public DevOnlyFragment$c(com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment) {
        super(1);
        this.e = devOnlyFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment = this.e;
        v.a item = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.J(devOnlyFragment);
        item.f(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
