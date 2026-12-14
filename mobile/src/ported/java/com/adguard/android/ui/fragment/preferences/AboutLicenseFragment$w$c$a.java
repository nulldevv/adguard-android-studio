package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$w$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c i;

    public AboutLicenseFragment$w$c$a(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item) {
        super(0);
        this.e = imageView;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        android.widget.ImageView imageView = this.e;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item2 = this.i;
        String text = item2.a();
        if (text != null) {
            android.widget.ImageView imageView2 = this.e;
            g5.k.F(item, context, text, (android.view.View) imageView2, false, 8, (Object) null);
            return;
        }
    }
}
