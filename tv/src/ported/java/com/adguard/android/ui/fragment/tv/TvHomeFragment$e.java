package com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt */
public final class TvHomeFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment e;

    public TvHomeFragment$e(com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment) {
        super(1);
        this.e = tvHomeFragment;
    }

    public final void a(F0.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it.a();
        if (!flag) {
            boolean flag2 = it instanceof F0.b$a;
            if (!flag2) {
                boolean flag3 = it instanceof F0.b$d;
                if (!flag3) {
                    boolean flag4 = it instanceof F0.b$b;
                    if (!flag4) {
                        boolean flag5 = it instanceof F0.b$c;
                        return;
                    }
                    com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment = this.e;
                    com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b item = com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b.License;
                    com.adguard.android.ui.fragment.tv.TvHomeFragment.q(tvHomeFragment, item);
                    return;
                }
                com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment2 = this.e;
                com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b item2 = com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b.Trial;
                com.adguard.android.ui.fragment.tv.TvHomeFragment.q(tvHomeFragment2, item2);
                return;
            }
            com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment3 = this.e;
            androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) tvHomeFragment3).getActivity();
            if (fragmentActivity != null) {
                c4.f item3 = c4.f.a;
                Class type = com.adguard.android.ui.activity.tv.TvAuthActivity.class;
                c4.f.i(item3, (android.content.Context) fragmentActivity, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
                ((android.app.Activity) fragmentActivity).finish();
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        F0.b item = (F0.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
