package com.adguard.android.ui.fragment.tv;

/** TvDialogUpgradeLicenseFragment.kt */
public final class TvDialogUpgradeLicenseFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment i;

    public TvDialogUpgradeLicenseFragment$b(android.widget.ImageView imageView, com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment tvDialogUpgradeLicenseFragment) {
        super(1);
        this.e = imageView;
        this.i = tvDialogUpgradeLicenseFragment;
    }

    public final void a(y4.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        Object object = it.a();
        String text = (String) object;
        if (text == null) {
            c4.g item = c4.g.a;
            android.widget.ImageView imageView = this.e;
            kotlin.jvm.internal.p.e((Object) imageView, "$imageView");
            com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment tvDialogUpgradeLicenseFragment = this.i;
            b2.u item2 = com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment.r(tvDialogUpgradeLicenseFragment);
            String text2 = b2.u.d(item2, (String) null, 1, (Object) null);
            c4.g.d(item, imageView, text2, 0, 4, (Object) null);
            return;
        }
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment tvDialogUpgradeLicenseFragment2 = this.i;
        c4.g item3 = c4.g.a;
        kotlin.jvm.internal.p.c((Object) imageView2);
        b2.u item4 = com.adguard.android.ui.fragment.tv.TvDialogUpgradeLicenseFragment.r(tvDialogUpgradeLicenseFragment2);
        String text3 = item4.c(text);
        c4.g.d(item3, imageView2, text3, 0, 4, (Object) null);
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
