package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$w$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c e;
    public final android.widget.ImageView i;

    public AboutLicenseFragment$w$c(com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item, android.widget.ImageView imageView) {
        super(1);
        this.e = item;
        this.i = imageView;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item2 = this.e;
        boolean flag = item2.c();
        if (!flag) {
            item.h(false);
            android.widget.ImageView imageView = this.i;
            com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item3 = this.e;
            com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a item4 = new com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a(imageView, item3);
            item.f((t7.a) item4);
            return;
        }
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item5 = this.e;
        String text = item5.a();
        if (text == null) {
            item.h(false);
            android.widget.ImageView imageView2 = this.i;
            com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item6 = this.e;
            com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a item7 = new com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a(imageView2, item6);
            item.f((t7.a) item7);
            return;
        }
        item.h(true);
        android.widget.ImageView imageView3 = this.i;
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c item8 = this.e;
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a item9 = new com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a(imageView3, item8);
        item.f((t7.a) item9);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
