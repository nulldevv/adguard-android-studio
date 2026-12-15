package lowered.com.adguard.android.ui.fragment.tv;

/** TvAboutLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) */
public final class TvAboutLicenseFragment$n {
    /** Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment; */
    public Object e;
    /** Lb2/a$c$c$h; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.s(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).e();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).i;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.I(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.r(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.T3.VisibilityExtensions.c(o0);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.p(o0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.T3.VisibilityExtensions.c(o0);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.w(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    api.T3.VisibilityExtensions.b(o0, i2, i3, o1);
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    i2 = 3;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.u0(o0, o1, o1, i2, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) self).e;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.Q(o0);
                    return;
            }
        }
    }
}
