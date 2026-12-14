package com.adguard.android.ui.fragment.tv.auth;

/** TvLogInTabFragment.kt */
public final class TvLogInTabFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final android.widget.TextView i;
    public final android.view.View j;
    public final com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment k;

    public TvLogInTabFragment$b(android.widget.ImageView imageView, android.widget.TextView textView, android.view.View view, com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment tvLogInTabFragment) {
        super(1);
        this.e = imageView;
        this.i = textView;
        this.j = view;
        this.k = tvLogInTabFragment;
    }

    public final void a(int value) {
        android.widget.ImageView imageView = this.e;
        ((android.view.View) imageView).setAlpha(0.0f);
        android.widget.TextView textView = this.i;
        ((android.view.View) textView).setAlpha(0.0f);
        android.view.View view = this.j;
        view.setAlpha(1.0f);
        com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment tvLogInTabFragment = this.k;
        b2.y item = com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment.p(tvLogInTabFragment);
        b2.y.n(item, (P1.b) null, 1, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        m6.E item = m6.E.a;
        return item;
    }
}
