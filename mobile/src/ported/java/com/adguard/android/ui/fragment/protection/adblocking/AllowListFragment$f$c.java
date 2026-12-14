package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;

    public AllowListFragment$f$c(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(2);
        this.e = allowListFragment;
    }

    public final void a(android.view.View sourceView, kotlin.jvm.functions.Function1 onSaveAction) {
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        kotlin.jvm.internal.p.g((Object) onSaveAction, "onSaveAction");
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.K(allowListFragment, sourceView, onSaveAction);
    }

    public Object invoke(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object2;
        this.a(view, function1);
        e7.E item = e7.E.a;
        return item;
    }
}
