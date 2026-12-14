package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$z$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HomeFragment$z$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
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
        String text3 = item4.X("home_screen", text2);
        g5.k.F(item3, (android.content.Context) fragmentActivity, text3, (android.view.View) null, false, 12, (Object) null);
    }
}
