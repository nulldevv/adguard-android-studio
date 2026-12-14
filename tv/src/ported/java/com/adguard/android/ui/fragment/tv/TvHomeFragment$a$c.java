package com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt */
public final class TvHomeFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment$a e;

    public TvHomeFragment$a$c(com.adguard.android.ui.fragment.tv.TvHomeFragment$a item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.f(it, "it");
        com.adguard.android.ui.fragment.tv.TvHomeFragment$a item = this.e;
        com.adguard.android.ui.view.tv.TvAnimatedMainSwitch tvAnimatedMainSwitch = item.d();
        ((android.view.View) tvAnimatedMainSwitch).setAlpha(0.0f);
        com.adguard.android.ui.fragment.tv.TvHomeFragment$a item2 = this.e;
        android.widget.TextView textView = com.adguard.android.ui.fragment.tv.TvHomeFragment$a.c(item2);
        ((android.view.View) textView).setAlpha(0.0f);
        com.adguard.android.ui.fragment.tv.TvHomeFragment$a item3 = this.e;
        android.widget.TextView textView2 = com.adguard.android.ui.fragment.tv.TvHomeFragment$a.b(item3);
        ((android.view.View) textView2).setAlpha(0.0f);
    }
}
