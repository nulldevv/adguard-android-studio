package com.adguard.android.ui.fragment.tv;

/** TvDialogAdGuardVpnQrFragment.kt */
public final class TvDialogAdGuardVpnQrFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;

    public TvDialogAdGuardVpnQrFragment$b(android.widget.ImageView imageView) {
        super(1);
        this.e = imageView;
    }

    public final void a(b2.g$b uiEffect) {
        kotlin.jvm.internal.p.f((Object) uiEffect, "uiEffect");
        boolean flag = uiEffect instanceof b2.g$b$a;
        if (!flag) {
            return;
        }
        c4.g item = c4.g.a;
        android.widget.ImageView imageView = this.e;
        kotlin.jvm.internal.p.e((Object) imageView, "$qrView");
        b2.g$b$a item2 = (b2.g$b$a) uiEffect;
        String text = item2.a();
        c4.g.d(item, imageView, text, 0, 4, (Object) null);
    }

    public Object invoke(Object object) {
        b2.g$b item = (b2.g$b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
