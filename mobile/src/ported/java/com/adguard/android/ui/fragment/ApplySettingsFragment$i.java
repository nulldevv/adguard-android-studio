package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final android.view.View k;

    public ApplySettingsFragment$i(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view) {
        super(1);
        this.e = applySettingsFragment;
        this.i = animationView;
        this.j = recyclerView;
        this.k = view;
    }

    public final void a(I2.j$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof I2.j$b;
        if (!flag) {
            boolean flag2 = it instanceof I2.j$d;
            if (!flag2) {
                boolean flag3 = it instanceof I2.j$e;
                if (!flag3) {
                    boolean flag4 = it instanceof I2.j$f;
                    if (!flag4) {
                        return;
                    }
                    com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
                    kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
                    kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                    android.view.View view = this.k;
                    kotlin.jvm.internal.p.f((Object) view, "$buttonsWrapper");
                    I2.j$f item = (I2.j$f) it;
                    com.adguard.android.ui.fragment.ApplySettingsFragment.I(applySettingsFragment, (android.view.View) animationView, recyclerView, view, item);
                    return;
                }
                com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment2 = this.e;
                com.adguard.android.ui.fragment.ApplySettingsFragment.A(applySettingsFragment2);
                return;
            }
            com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment3 = this.e;
            com.adguard.android.ui.fragment.ApplySettingsFragment.K(applySettingsFragment3);
            return;
        }
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment4 = this.e;
        com.adguard.android.ui.fragment.ApplySettingsFragment.J(applySettingsFragment4);
    }

    public Object invoke(Object object) {
        I2.j$a item = (I2.j$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
