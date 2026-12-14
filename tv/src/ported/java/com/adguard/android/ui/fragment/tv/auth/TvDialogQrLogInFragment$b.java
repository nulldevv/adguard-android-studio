package com.adguard.android.ui.fragment.tv.auth;

/** TvDialogQrLogInFragment.kt */
public final class TvDialogQrLogInFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;

    public TvDialogQrLogInFragment$b(android.widget.ImageView imageView, com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment tvDialogQrLogInFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = imageView;
        this.i = tvDialogQrLogInFragment;
        this.j = animationView;
    }

    public final void a(b2.q$b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        c4.g item = c4.g.a;
        android.widget.ImageView imageView = this.e;
        kotlin.jvm.internal.p.e((Object) imageView, "$qrCode");
        String text = it.a();
        c4.g.d(item, imageView, text, 0, 4, (Object) null);
        boolean flag = it.b();
        if (!flag) {
            d4.a item2 = d4.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
            android.view.View[] array = new android.view.View[1];
            array[0] = animationView;
            android.widget.ImageView imageView2 = this.e;
            android.view.View[] array2 = new android.view.View[1];
            array2[0] = imageView2;
            d4.a.p(item2, array, false, array2, false, (B6.a) null, 26, (Object) null);
            return;
        }
        com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment tvDialogQrLogInFragment = this.i;
        com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment.r(tvDialogQrLogInFragment);
    }

    public Object invoke(Object object) {
        b2.q$b item = (b2.q$b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
