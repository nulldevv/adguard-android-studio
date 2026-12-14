package com.adguard.android.ui.fragment.preferences;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$w$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c e;
    public final android.widget.ImageView i;
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment j;

    public AboutLicenseFragment$w$d(com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item, android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment) {
        super(1);
        this.e = item;
        this.i = imageView;
        this.j = aboutLicenseFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item2 = this.e;
        boolean flag = item2.e();
        item.h(flag);
        android.widget.ImageView imageView = this.i;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment = this.j;
        android.widget.ImageView imageView2 = this.i;
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a item3 = new com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a(aboutLicenseFragment, imageView2);
        item.f((a) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
