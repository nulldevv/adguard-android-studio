package com.adguard.android.ui.fragment.preferences;

/** WatchdogFragment.kt */
public final class WatchdogFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.WatchdogFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS i;

    public WatchdogFragment$g(com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = watchdogFragment;
        this.i = constructITS;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment = this.e;
        boolean flag2 = com.adguard.android.ui.fragment.preferences.WatchdogFragment.B(watchdogFragment);
        if (!flag2) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.i;
            constructITS.setCheckedQuietly(false);
            com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment2 = this.e;
            androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) watchdogFragment2).getActivity();
            if (fragmentActivity != null) {
                com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment3 = this.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.i;
                com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a item = new com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a(fragmentActivity, constructITS2);
                b2.o0.a((b2.m0) watchdogFragment3, (android.app.Activity) fragmentActivity, (android.view.View) constructITS2, (t7.a) item);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment4 = this.e;
        a1.a item2 = com.adguard.android.ui.fragment.preferences.WatchdogFragment.C(watchdogFragment4);
        item2.M9(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
