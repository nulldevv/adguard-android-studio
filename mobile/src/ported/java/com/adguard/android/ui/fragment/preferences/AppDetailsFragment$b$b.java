package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;

    public AppDetailsFragment$b$b(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment) {
        super(1);
        this.e = appDetailsFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        I2.i item = com.adguard.android.ui.fragment.preferences.AppDetailsFragment.I(appDetailsFragment);
        item.m(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
