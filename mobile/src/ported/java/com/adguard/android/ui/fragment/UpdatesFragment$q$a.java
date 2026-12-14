package com.adguard.android.ui.fragment;

/** UpdatesFragment.kt */
public final class UpdatesFragment$q$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.UpdatesFragment e;
    public final i.c i;

    public UpdatesFragment$q$a(com.adguard.android.ui.fragment.UpdatesFragment updatesFragment, i.c item) {
        super(0);
        this.e = updatesFragment;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.e;
        i.c item = this.i;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = com.adguard.android.ui.fragment.UpdatesFragment.P(updatesFragment);
        if (constructITI != null) {
            com.adguard.android.ui.fragment.UpdatesFragment.e0(updatesFragment, item, (android.view.View) constructITI);
            return;
        }
        kotlin.jvm.internal.p.x("updateApplicationView");
        com.adguard.android.ui.fragment.UpdatesFragment.e0(updatesFragment, item, (android.view.View) null);
    }
}
