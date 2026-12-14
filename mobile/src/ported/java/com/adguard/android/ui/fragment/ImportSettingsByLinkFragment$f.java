package com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public ImportSettingsByLinkFragment$f(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = importSettingsByLinkFragment;
        this.i = animationView;
        this.j = recyclerView;
        this.k = collapsingView;
    }

    public final void a(I2.L$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof I2.L$b;
        if (!flag) {
            boolean flag2 = it instanceof I2.L$e;
            if (!flag2) {
                boolean flag3 = it instanceof I2.L$f;
                if (!flag3) {
                    boolean flag4 = it instanceof I2.L$c;
                    if (!flag4) {
                        return;
                    }
                    com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.e;
                    com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.N(importSettingsByLinkFragment);
                    return;
                }
                com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment2 = this.e;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
                kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
                androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
                kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment3 = this.e;
                android.widget.Button button = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.G(importSettingsByLinkFragment3);
                if (button != null) {
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
                    kotlin.jvm.internal.p.f((Object) collapsingView, "$collapsingView");
                    com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment4 = this.e;
                    android.widget.ProgressBar progressBar = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.H(importSettingsByLinkFragment4);
                    if (progressBar != null) {
                        I2.L$f item = (I2.L$f) it;
                        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.M(importSettingsByLinkFragment2, (android.view.View) animationView, recyclerView, button, (android.view.View) collapsingView, progressBar, item);
                        return;
                    }
                    kotlin.jvm.internal.p.x("progressBar");
                    I2.L$f item2 = (I2.L$f) it;
                    com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.M(importSettingsByLinkFragment2, (android.view.View) animationView, recyclerView, button, (android.view.View) collapsingView, (android.widget.ProgressBar) null, item2);
                    return;
                }
                kotlin.jvm.internal.p.x("button");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.k;
                kotlin.jvm.internal.p.f((Object) collapsingView2, "$collapsingView");
                com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment5 = this.e;
                android.widget.ProgressBar progressBar2 = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.H(importSettingsByLinkFragment5);
                if (progressBar2 != null) {
                    I2.L$f item3 = (I2.L$f) it;
                    com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.M(importSettingsByLinkFragment2, (android.view.View) animationView, recyclerView, (android.widget.Button) null, (android.view.View) collapsingView2, progressBar2, item3);
                    return;
                }
                kotlin.jvm.internal.p.x("progressBar");
                I2.L$f item4 = (I2.L$f) it;
                com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.M(importSettingsByLinkFragment2, (android.view.View) animationView, recyclerView, (android.widget.Button) null, (android.view.View) collapsingView2, (android.widget.ProgressBar) null, item4);
                return;
            }
            com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment6 = this.e;
            com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.P(importSettingsByLinkFragment6);
            return;
        }
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment7 = this.e;
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.O(importSettingsByLinkFragment7);
    }

    public Object invoke(Object object) {
        I2.L$a item = (I2.L$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
