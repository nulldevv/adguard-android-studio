package com.adguard.android.ui.fragment;
import e7.E;
import e.f;
import W4.r;

/** UpdatesFragment.kt */
public final class UpdatesFragment$N extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.UpdatesFragment i;

    public UpdatesFragment$N(android.view.View view, com.adguard.android.ui.fragment.UpdatesFragment updatesFragment) {
        super(1);
        this.e = view;
        this.i = updatesFragment;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.view.View view = this.e;
        int value = f.t8;
        android.view.View view2 = view.findViewById(value);
        kotlin.jvm.internal.p.d((Object) view2);
        r.b(view2, false, 1, (Object) null);
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.i;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = com.adguard.android.ui.fragment.UpdatesFragment.T(updatesFragment);
        if (constructITI != null) {
            r.b((android.view.View) constructITI, false, 1, (Object) null);
            return;
        }
        kotlin.jvm.internal.p.x("updateSafebrowsingView");
        r.b((android.view.View) null, false, 1, (Object) null);
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object;
        this.a(constructITI);
        E item = E.a;
        return item;
    }
}
