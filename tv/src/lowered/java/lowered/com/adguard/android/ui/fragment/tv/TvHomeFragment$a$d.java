package lowered.com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt (com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) */
public final class TvHomeFragment$a$d {
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i0 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l4 = 0L;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o1 = api.d4.Animation.a;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).getMainSwitch();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.c(o0);
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.b(o2);
        i3 = 3;
        o3 = new api.android.view.View[i3];
        i8 = 0;
        o8 = null;
        ((Object[]) o3)[i8] = arg1;
        iA1 = 1;
        ((Object[]) o3)[iA1] = o0;
        iA1 = 2;
        ((Object[]) o3)[iA1] = o2;
        i6 = 6;
        i7 = 0;
        o7 = null;
        iA1 = 0;
        arg1 = null;
        l4 = 0L;
        o2 = o3;
        i3 = iA1;
        api.d4.Animation.h(o1, o2, i3, l4, i6, o7);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        arg1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.c(arg1);
        i0 = api.e.j.G0;
        ((api.android.widget.TextView) arg1).setText(i0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        arg1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.b(arg1);
        i0 = api.e.j.D0;
        ((api.android.widget.TextView) arg1).setText(i0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).getMainSwitch();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) self).e;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.a(o0);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).e(i8, i8, o0);
        return;
    }
}
