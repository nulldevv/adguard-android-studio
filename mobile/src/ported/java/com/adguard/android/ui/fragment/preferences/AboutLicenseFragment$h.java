package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment e;
    public final w2.a i;

    public AboutLicenseFragment$h(com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment, w2.a item) {
        super(0);
        this.e = aboutLicenseFragment;
        this.i = item;
    }

    public final N0.c a() {
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment = this.e;
        I2.b item = com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(aboutLicenseFragment);
        w2.a item2 = this.i;
        String text = item2.a();
        N0.f item3 = item.j(text);
        boolean flag = item3 instanceof N0.f$a;
        if (!flag) {
            boolean flag2 = item3 instanceof N0.f$b;
            if (!flag2) {
                boolean flag3 = item3 instanceof N0.f$c;
                if (!flag3) {
                    boolean flag4 = item3 instanceof N0.f$d;
                    if (!flag4) {
                        boolean flag5 = item3 instanceof N0.f$f;
                        if (!flag5) {
                            boolean flag6 = item3 instanceof N0.f$e;
                            if (!flag6) {
                                e7.l item4 = new e7.l();
                                throw item4;
                            }
                            w2.b item5 = w2.b.License;
                            N0.c$b item6 = new N0.c$b(item5);
                            return item6;
                        }
                        N0.c$a item7 = N0.c$a.a;
                        return item7;
                    }
                    N0.c$a item8 = N0.c$a.a;
                    return item8;
                }
                N0.c$a item9 = N0.c$a.a;
                return item9;
            }
            N0.c$a item10 = N0.c$a.a;
            return item10;
        }
        N0.c$a item11 = N0.c$a.a;
        return item11;
    }

    public Object invoke() {
        N0.c item = this.a();
        return item;
    }
}
