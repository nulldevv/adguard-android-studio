package com.adguard.android.ui.fragment;

/** UpdatesFragment.kt */
public final class UpdatesFragment$U extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.UpdatesFragment e;

    public UpdatesFragment$U(com.adguard.android.ui.fragment.UpdatesFragment updatesFragment) {
        super(0);
        this.e = updatesFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.e;
        I2.d0 item = com.adguard.android.ui.fragment.UpdatesFragment.U(updatesFragment);
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment2 = this.e;
        I2.d0 item2 = com.adguard.android.ui.fragment.UpdatesFragment.U(updatesFragment2);
        java.util.Set set = item2.A();
        java.util.Set set2 = f7.V.m(set, (Object) "snack about updating filters");
        item.S(set2);
    }
}
