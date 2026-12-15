package lowered.com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt (com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) */
public final class TvHomeFragment$a$f {
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l4 = 0L;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o1 = api.d4.Animation.a;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).getMainSwitch();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.c(o0);
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.b(o2);
        i3 = 3;
        o3 = new api.android.view.View[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = arg1;
        iA1 = 1;
        ((Object[]) o3)[iA1] = o0;
        i0 = 2;
        ((Object[]) o3)[i0] = o2;
        i6 = 6;
        i7 = 0;
        o7 = null;
        i0 = 0;
        o0 = null;
        l4 = 0L;
        o2 = o3;
        i3 = i0;
        api.d4.Animation.h(o1, o2, i3, l4, i6, o7);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.c(o0);
        i1 = api.e.j.H0;
        ((api.android.widget.TextView) o0).setText(i1);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.b(o0);
        i1 = api.e.j.x3;
        ((api.android.widget.TextView) o0).setText(i1);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) o0).getMainSwitch();
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) self).e;
        o1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.a(o1);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) o0).e(iA1, iA1, o1);
        return;
    }
}
