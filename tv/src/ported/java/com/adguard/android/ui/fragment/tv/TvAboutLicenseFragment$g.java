package com.adguard.android.ui.fragment.tv;

/** TvAboutLicenseFragment.kt */
public final class TvAboutLicenseFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment e;

    public TvAboutLicenseFragment$g(com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment tvAboutLicenseFragment) {
        super(1);
        this.e = tvAboutLicenseFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment tvAboutLicenseFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) tvAboutLicenseFragment).getActivity();
        if (fragmentActivity != null) {
            com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment tvAboutLicenseFragment2 = this.e;
            androidx.lifecycle.Lifecycle lifecycle = ((androidx.fragment.app.Fragment) tvAboutLicenseFragment2).getLifecycle();
            kotlin.jvm.internal.p.e((Object) lifecycle, "<get-lifecycle>(...)");
            G1.b.a((G1.a) tvAboutLicenseFragment, (android.app.Activity) fragmentActivity, lifecycle, it);
            return;
        }
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
