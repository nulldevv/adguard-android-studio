package lowered.com.adguard.android.ui.fragment.tv;

/** TvAboutLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) */
public final class TvAboutLicenseFragment$j {
    /** Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.M(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.x(arg1);
                    ((api.b2.TvAboutLicenseViewModel) arg1).k();
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.r(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.p(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o2 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.t(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o3 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.q(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o4 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.w(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.u(arg1);
                    arg1 = new api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI[] {(api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o1, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o2, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o3, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o4, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o5};
                    arg1 = api.n6.q.p(arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.C(o0, o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
