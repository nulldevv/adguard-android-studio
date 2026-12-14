package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$A$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HomeFragment$A$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(0);
        this.e = homeFragment;
        this.i = fragmentActivity;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        I2.G item = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        I2.G$j item2 = item.a0();
        item2.j();
        g5.k item3 = g5.k.a;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        D1.h item4 = com.adguard.android.ui.fragment.HomeFragment.D(homeFragment2);
        com.adguard.android.ui.fragment.HomeFragment homeFragment3 = this.e;
        D1.a item5 = com.adguard.android.ui.fragment.HomeFragment.B(homeFragment3);
        z1.i item6 = item5.m();
        String text = ((Enum) item6).name();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toLowerCase(locale);
        kotlin.jvm.internal.p.f((Object) text2, "toLowerCase(...)");
        com.adguard.android.ui.fragment.HomeFragment homeFragment4 = this.e;
        Y2.c item7 = com.adguard.android.ui.fragment.HomeFragment.z(homeFragment4);
        boolean flag = item7.a();
        String text3 = String.valueOf(flag);
        String text4 = item4.b0("home_screen", text2, text3);
        g5.k.F(item3, (android.content.Context) fragmentActivity, text4, (android.view.View) null, false, 12, (Object) null);
    }
}
