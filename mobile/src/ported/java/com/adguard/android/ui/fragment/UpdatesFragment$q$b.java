package com.adguard.android.ui.fragment;

/** UpdatesFragment.kt */
public final class UpdatesFragment$q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.UpdatesFragment e;

    public UpdatesFragment$q$b(com.adguard.android.ui.fragment.UpdatesFragment updatesFragment) {
        super(1);
        this.e = updatesFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        g5.k item = g5.k.a;
        android.content.Context context = it.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.e;
        D1.h item2 = com.adguard.android.ui.fragment.UpdatesFragment.K(updatesFragment);
        String text = item2.c0();
        g5.k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
