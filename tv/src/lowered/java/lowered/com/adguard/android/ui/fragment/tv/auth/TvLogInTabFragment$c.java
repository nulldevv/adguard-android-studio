package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvLogInTabFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) */
public final class TvLogInTabFragment$c {
    /** Landroidx/navigation/NavController; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment; */
    public Object l;

    /** <init>(Landroidx/navigation/NavController;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lb2/y$c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        long l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    o3 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o3);
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).e;
                    o3 = ((api.androidx.navigation.NavController) o3).getCurrentBackStackEntry();
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i3 = ((api.androidx.navigation.NavDestination) o3).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 4; continue;
                case 3:
                    o3 = o4;
                case 4:
                    i5 = api.e.e.Q1;
                    o6 = "$qrCode";
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i7 = ((api.java.lang.Integer) o3).intValue();
                    if (i7 != i5) { block = 8; continue; }
                case 7:
                    o8 = api.c4.QRCodeGenerator.a;
                    o9 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i;
                    api.kotlin.jvm.internal.Intrinsics.e(o9, o6);
                    o3 = ((api.b2.TvLogInViewModel$c) arg1).a();
                    o10 = ((api.b2.TvLogInViewModel$d) o3).a();
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    api.c4.QRCodeGenerator.d(o8, o9, o10, i11, i12, o13);
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j;
                    o4 = ((api.android.view.View) o3).getContext();
                    o5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    i5 = api.e.h.c;
                    i6 = ((api.b2.TvLogInViewModel$c) arg1).b();
                    i7 = api.e.j.i4;
                    i8 = ((api.b2.TvLogInViewModel$c) arg1).b();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    o4 = api.B2.StringExtensions.b(o4, i5, i6, i7, o8);
                    ((api.android.widget.TextView) o3).setText(o4);
                    o5 = api.d4.Animation.a;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).k;
                    o6 = new api.android.view.View[] {(api.android.view.View) o3};
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j;
                    o8 = new api.android.view.View[i2];
                    ((Object[]) o8)[i1] = o3;
                    ((Object[]) o8)[i0] = o4;
                    i11 = 26;
                    i12 = 0;
                    o12 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    api.d4.Animation.p(o5, o6, i7, o8, i9, o10, i11, o12);
                    block = 21; continue;
                case 8:
                    i5 = api.e.e.P1;
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i7 = ((api.java.lang.Integer) o3).intValue();
                    if (i7 != i5) { block = 12; continue; }
                case 11:
                    o8 = api.c4.QRCodeGenerator.a;
                    o9 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i;
                    api.kotlin.jvm.internal.Intrinsics.e(o9, o6);
                    o3 = ((api.b2.TvLogInViewModel$c) arg1).a();
                    o10 = ((api.b2.TvLogInViewModel$d) o3).b();
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    api.c4.QRCodeGenerator.d(o8, o9, o10, i11, i12, o13);
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j;
                    i4 = api.e.j.h4;
                    ((api.android.widget.TextView) o3).setText(i4);
                    o5 = api.d4.Animation.a;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).k;
                    o6 = new api.android.view.View[] {(api.android.view.View) o3};
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j;
                    o8 = new api.android.view.View[i2];
                    ((Object[]) o8)[i1] = o3;
                    ((Object[]) o8)[i0] = o4;
                    i11 = 26;
                    i12 = 0;
                    o12 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    api.d4.Animation.p(o5, o6, i7, o8, i9, o10, i11, o12);
                    block = 21; continue;
                case 12:
                    i5 = api.e.e.R1;
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    if (i3 != i5) { block = 21; continue; }
                case 15:
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).l;
                    o3 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment.o(o3);
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    o4 = ((api.android.view.View) o3).findFocus();
                case 17:
                    if (o4 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i3 = api.e.e.Q0;
                    ((api.android.view.View) o4).setNextFocusDownId(i3);
                case 20:
                    o5 = api.d4.Animation.a;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).k;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).i;
                    o6 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).j;
                    i7 = 3;
                    o7 = new api.android.view.View[i7];
                    ((Object[]) o7)[i1] = o3;
                    ((Object[]) o7)[i0] = o4;
                    ((Object[]) o7)[i2] = o6;
                    i11 = 14;
                    i12 = 0;
                    o12 = null;
                    i0 = 0;
                    o0 = null;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    o6 = o7;
                    i7 = i0;
                    api.d4.Animation.l(o5, o6, i7, l8, o10, i11, o12);
                case 21:
                    i0 = (arg1 instanceof api.b2.TvLogInViewModel$c$a ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o1 = api.c4.Navigation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).l;
                    o2 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvLogInViewModel$c$a.class);
                    arg1 = ((api.b2.TvLogInViewModel$c$a) arg1).c();
                    o0 = "activation_type_key";
                    ((api.android.os.Bundle) o4).putSerializable(o0, arg1);
                    arg1 = api.m6.Unit.a;
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.tv.TvSuccessLicenseOrTrialActivationActivity.class;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.c4.Navigation.i(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).l;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 25; continue; }
                case 23:
                    ((api.android.app.Activity) arg1).finish();
                    block = 25; continue;
                case 24:
                    iA1 = (arg1 instanceof api.b2.TvLogInViewModel$c$b ? 1 : 0);
                case 25:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.b2.TvLogInViewModel$c.class);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
