package lowered.com.adguard.android.ui.fragment.tv;

/** TvAboutLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) */
public final class TvAboutLicenseFragment$m {
    /** Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment; */
    public Object e;
    /** Lb2/a$c$c$g; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.s(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).e();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).i;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.I(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.r(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.T3.VisibilityExtensions.b(o0, i3, i2, o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.p(o0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.T3.VisibilityExtensions.b(o0, i3, i2, o1);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.w(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.T3.VisibilityExtensions.c(o0);
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).i;
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$g) o1).e();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).i;
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$g) o2).a();
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.L(o0, o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.Q(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).i;
                    i0 = ((api.b2.TvAboutLicenseViewModel$c$c$g) o0).i();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) self).e;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y(o0);
                case 10:
                    return;
            }
        }
    }
}
