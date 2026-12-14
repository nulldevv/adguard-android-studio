package com.adguard.android.ui.fragment.preferences;

/** DevOnlyFragment.kt */
public final class DevOnlyFragment$b extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.DevOnlyFragment e;

    public DevOnlyFragment$b(com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment) {
        super(0);
        this.e = devOnlyFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment = this.e;
        J0.a item = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.K(devOnlyFragment);
        J0.b item2 = J0.b.ApplicationUpdate;
        com.adguard.mobile.multikit.common.management.periodic_job.b item3 = item.d(item2);
        if (item3 == null) {
            return;
        }
        item3.d();
    }
}
