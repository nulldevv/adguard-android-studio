package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** FragmentExtensions.kt */
public final class TvDialogAllowlistRemoveItemFragment$e extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public TvDialogAllowlistRemoveItemFragment$e(String text) {
        super(0);
        this.e = text;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invokeTyped() {
        String text = this.e;
        y2.n item = new y2.n(text, false);
        return item;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelProvider$Factory factory = this.invokeTyped();
        return factory;
    }
}
