package lowered.com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt (com.adguard.android.ui.fragment.preferences.AppDetailsFragment) */
public final class AppDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$a; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object localization;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.p = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$r) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AppDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).localization = o0;
        return;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.i0(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;ILandroid/view/View;)V */
    public static void C(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.m0(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.k0(arg1, arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.q0(arg1, arg2);
        return;
    }

    /** F(LL4/b;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.o0(arg1, arg2);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/content/Context;LI2/i$c;)Ljava/lang/String; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).b0(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;)Lx5/n; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).getIconCache();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;)LI2/i; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;[IILandroid/os/Bundle;)V */
    public static void J(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Ljava/lang/String;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).g0(arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZZIIZLe7/n;Lkotlin/jvm/functions/Function1;)V */
    public static void L(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).h0(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Ljava/lang/String;Ljava/lang/String;Lc1/j;)V */
    public static void M(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).j0(arg2, arg3, arg4, arg5);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LI2/i$e$b;I)V */
    public static void N(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).l0(arg2, arg3, arg4);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/view/View;LI2/i$e$b;)V */
    public static void O(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).n0(arg2, arg3);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;ZZLjava/lang/Integer;)V */
    public static void P(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).p0(arg2, arg3, arg4, arg5);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZLjava/lang/CharSequence;)V */
    public static void Q(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).r0(arg2, arg3, arg4);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).s0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;LI2/i$c;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg1).t0(arg2, arg3);
        return;
    }

    /** e0()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** i0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/view/View;)V */
    public static void i0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        arg3 = "$this_setUp";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = 0;
        arg3 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setCheckedQuietly(iA2);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) arg1).$init();
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) arg2).c0();
        o3 = api.x3.BundleExtensions.i(arg1, arg2);
        i7 = 56;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** k0(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void k0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = api.e.f.q5;
        arg3 = new int[] {iA2};
        i0 = api.e.f.j4;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "package_name";
        ((api.android.os.BaseBundle) o1).putString(o2, arg2);
        arg2 = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) arg1).s(arg3, i0, o1);
        return;
    }

    /** m0(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;ILandroid/view/View;)V */
    public static void m0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        iA2 = api.e.f.O4;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "app_uid_key";
        ((api.android.os.BaseBundle) o0).putInt(o1, arg2);
        oA1 = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) arg1).o(iA2, o0);
        return;
    }

    /** o0(LL4/b;Landroid/view/View;)V */
    public static void o0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** q0(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;Landroid/view/View;)V */
    public static void q0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.l5;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.NavigationFragment.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** T(Ljava/lang/StringBuilder;Landroid/content/Context;ILjava/lang/Integer;)Ljava/lang/StringBuilder; */
    public static Object T(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    arg2 = ((api.android.content.Context) arg2).getString(arg3, arg4);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg3 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$3(arg3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** U(Ljava/lang/StringBuilder;Landroid/content/Context;ILjava/lang/String;)Ljava/lang/StringBuilder; */
    public static Object U(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg4).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    arg2 = ((api.android.content.Context) arg2).getString(arg3, arg4);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** V(ZZIII)I */
    public static int V(Object self, int filteringForAppEnabled, int allowed, int iconFilteringDisabled, int iconAllowed, int iconDisallowed) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filteringForAppEnabled != 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    if (allowed == 0) { block = 4; continue; }
                case 3:
                    iconFilteringDisabled = iconAllowed;
                    block = 5; continue;
                case 4:
                    iconFilteringDisabled = iconDisallowed;
                case 5:
                    return iconFilteringDisabled;
            }
        }
    }

    /** W(ZZ)I */
    public static int W(Object self, int filteringForAppEnabled, int allowed) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = api.e.e.F0;
        i4 = api.e.e.G0;
        i5 = api.e.e.E0;
        o0 = self;
        i1 = filteringForAppEnabled;
        i2 = allowed;
        filteringForAppEnabled = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) o0).V(i1, i2, i3, i4, i5);
        return filteringForAppEnabled;
    }

    /** X(ZZ)I */
    public static int X(Object self, int filteringForAppEnabled, int allowed) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = api.e.e.B0;
        i4 = api.e.e.C0;
        i5 = api.e.e.A0;
        o0 = self;
        i1 = filteringForAppEnabled;
        i2 = allowed;
        filteringForAppEnabled = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) o0).V(i1, i2, i3, i4, i5);
        return filteringForAppEnabled;
    }

    /** Y(ZZ)I */
    public static int Y(Object self, int filteringForAppEnabled, int allowed) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = api.e.e.u2;
        i4 = api.e.e.v2;
        i5 = api.e.e.t2;
        o0 = self;
        i1 = filteringForAppEnabled;
        i2 = allowed;
        filteringForAppEnabled = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) o0).V(i1, i2, i3, i4, i5);
        return filteringForAppEnabled;
    }

    /** Z(ZZ)I */
    public static int Z(Object self, int filteringForAppEnabled, int allowed) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = api.e.e.o3;
        i4 = api.e.e.p3;
        i5 = api.e.e.n3;
        o0 = self;
        i1 = filteringForAppEnabled;
        i2 = allowed;
        filteringForAppEnabled = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) o0).V(i1, i2, i3, i4, i5);
        return filteringForAppEnabled;
    }

    /** a0(ZZ)I */
    public static int a0(Object self, int filteringForAppEnabled, int allowed) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = api.e.e.k3;
        i4 = api.e.e.l3;
        i5 = api.e.e.j3;
        o0 = self;
        i1 = filteringForAppEnabled;
        i2 = allowed;
        filteringForAppEnabled = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) o0).V(i1, i2, i3, i4, i5);
        return filteringForAppEnabled;
    }

    /** b0(Landroid/content/Context;LI2/i$c;)Ljava/lang/String; */
    public static Object b0(Object self, Object context, Object appInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = api.e.l.a2;
                    o2 = ((api.I2.AppDetailsViewModel$c) appInfo).c();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i4 = 1;
                case 3:
                    try {
                        o2 = api.java.util.Arrays.copyOf(o2, i4);
                        o3 = ((api.android.content.Context) context).getString(i1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = "";
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$3(o3);
                    o1 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i3 = api.e.l.Y1;
                    o4 = ((api.I2.AppDetailsViewModel$c) appInfo).b();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).T(o0, context, i3, o4);
                    i3 = api.e.l.c2;
                    i4 = ((api.I2.AppDetailsViewModel$c) appInfo).e();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).T(o0, context, i3, o4);
                    i3 = api.e.l.b2;
                    i4 = ((api.I2.AppDetailsViewModel$c) appInfo).d();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).T(o0, context, i3, o4);
                    i3 = api.e.l.d2;
                    o4 = ((api.I2.AppDetailsViewModel$c) appInfo).f();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).U(o0, context, i3, o4);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.X1;
                    l2 = ((api.I2.AppDetailsViewModel$c) appInfo).a();
                    appInfo = api.java.lang.String.valueOf(l2);
                    context = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).U(o0, context, i1, appInfo);
                    context = ((api.java.lang.StringBuilder) context).$toString();
                    appInfo = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(context, appInfo);
                    return context;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).c0();
        return o0;
    }

    /** c0()Lz/e; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AppSettingsScreen;
        return o0;
    }

    /** d0()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** f0()LI2/i; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AppDetailsViewModel.class);
        return o0;
    }

    /** g0(Ljava/lang/String;)V */
    public static void g0(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.settings.APPLICATION_DETAILS_SETTINGS";
                    ((api.android.content.Intent) o0).$init(o1);
                    o1 = "android.intent.category.DEFAULT";
                    ((api.android.content.Intent) o0).addCategory(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "package:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o1).$toString();
                    packageName = api.android.net.Uri.parse(packageName);
                    ((api.android.content.Intent) o0).setData(packageName);
                case 1:
                    try {
                        ((api.androidx.fragment.app.Fragment) self).startActivity(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    packageName = caughtError;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment.q;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Settings activity for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " not found!";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).error(o0, packageName);
                case 4:
                    return;
            }
        }
    }

    /** h0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZZIIZLe7/n;Lkotlin/jvm/functions/Function1;)V */
    public static void h0(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null, oA4 = null, oA5 = null, oA6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$g) o0).$init(arg1, arg3, arg4, arg5);
                    oA4 = api.java.lang.Boolean.valueOf(arg2);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(oA4);
                    oA3 = api.X4.ViewColorStrategyExtensions.j(arg3);
                    api.X4.ViewColorStrategyExtensions.h(arg1, oA3);
                    arg3 = 0;
                    oA3 = null;
                    if (arg6 == 0) { block = 8; continue; }
                case 1:
                    oA4 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$d) oA4).$init(o0, arg8);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(arg2, oA4);
                    if (arg7 == null) { block = 4; continue; }
                case 2:
                    oA2 = ((api.e7.Tuples$n) arg7).c();
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.CharSequence.class);
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNote2(oA2);
                    block = 5; continue;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNote(oA3);
                case 5:
                    if (arg7 == null) { block = 12; continue; }
                case 6:
                    oA2 = ((api.e7.Tuples$n) arg7).d();
                    oA2 = bridge.Runtime.cast(oA2, api.android.text.method.MovementMethod.class);
                    if (oA2 == null) { block = 12; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNoteMovementMethod(oA2);
                    block = 12; continue;
                case 8:
                    oA2 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$e) oA2).$init(arg1, self);
                    arg4 = 0;
                    oA4 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(arg4, oA2);
                    oA2 = api.W1.u.$allocate();
                    ((api.W1.u) oA2).$init(arg1, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(oA2);
                    oA2 = ((api.android.view.View) arg1).getContext();
                    oA5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, oA5);
                    arg6 = api.e.b.E;
                    arg2 = api.y3.ColorExtensions.a(oA2, arg6);
                    oA2 = api.y3.ColorExtensions.c(arg2, arg4);
                    oA4 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    oA6 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$f) oA6).$init(arg1, self);
                    arg7 = "showPromoActivity";
                    oA6 = api.e7.Tuples$t.a(arg7, oA6);
                    oA6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) oA6};
                    ((api.j5.CustomizableLinkMovementMethod) oA4).$init(arg1, oA6);
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, oA5);
                    arg5 = api.e.l.Z3;
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) arg7};
                    if (arg5 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg3 = 2;
                    oA2 = api.java.util.Arrays.copyOf(oA2, arg3);
                    oA2 = ((api.android.content.Context) oA6).getString(arg5, oA2);
                    arg3 = 63;
                    oA3 = api.androidx.core.text.HtmlCompat.fromHtml(oA2, arg3);
                case 11:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNote2(oA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNoteMovementMethod(oA4);
                case 12:
                    return;
            }
        }
    }

    /** j0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Ljava/lang/String;Ljava/lang/String;Lc1/j;)V */
    public static void j0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg3;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).getIconCache();
                    o2 = ((api.x5.MemCache) o2).i(o1);
                    o2 = bridge.Runtime.cast(o2, api.E5.Icon.class);
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.E5.Icon) o2).a();
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    api.p5.StartImage$a.b(arg1, o2, i4, i5, o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(arg2);
                    o6 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o2);
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).getLocalization();
                    l8 = ((api.c1.Statistics3) arg4).a();
                    l10 = ((api.c1.Statistics3) arg4).b();
                    l12 = ((api.c1.Statistics3) arg4).c();
                    o2 = api.m2.RequestsStatsSummaryExtensions.a(o6, o7, l8, l10, l12);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary2(o2);
                    i2 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg1, i2, i4, i5, o3);
                    o2 = api.W1.s.$allocate();
                    o3 = self;
                    ((api.W1.s) o2).$init(self, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o2);
                    return;
            }
        }
    }

    /** l0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LI2/i$e$b;I)V */
    public static void l0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.AppDetailsViewModel$e$b) arg2).i();
                    i1 = ((api.I2.AppDetailsViewModel$e$b) arg2).t();
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).Z(i0, i1);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.FirstBottomImage$a.a(arg1, i1, i2, i3, o4);
                    i1 = ((api.I2.AppDetailsViewModel$e$b) arg2).u();
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).a0(i0, i1);
                    api.p5.SecondBottomImage$a.a(arg1, i1, i2, i3, o4);
                    i1 = ((api.I2.AppDetailsViewModel$e$b) arg2).f();
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).W(i0, i1);
                    api.p5.ThirdBottomImage$a.a(arg1, i1, i2, i3, o4);
                    i1 = ((api.I2.AppDetailsViewModel$e$b) arg2).g();
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).X(i0, i1);
                    api.p5.FourthBottomImage$a.a(arg1, i1, i2, i3, o4);
                    iA2 = ((api.I2.AppDetailsViewModel$e$b) arg2).q();
                    iA2 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).Y(i0, iA2);
                    api.p5.FifthBottomImage$a.a(arg1, iA2, i2, i3, o4);
                    iA2 = api.e.l.Gh;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII) arg1).setMiddleSummary(iA2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA2 = api.e.e.t1;
                    block = 3; continue;
                case 2:
                    iA2 = api.e.e.s1;
                case 3:
                    api.p5.StartImage$a.a(arg1, iA2, i2, i3, o4);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.W1.t.$allocate();
                    ((api.W1.t) arg2).$init(self, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(arg2);
                case 5:
                    return;
            }
        }
    }

    /** n0(Landroid/view/View;LI2/i$e$b;)V */
    public static void n0(Object self, Object option, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h) o1).$init(self, configuration, option);
        configuration = api.L4.PopupPackager$f.a(option, i0, o1);
        o0 = api.W1.v.$allocate();
        ((api.W1.v) o0).$init(configuration);
        ((api.android.view.View) option).setOnClickListener(o0);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.r1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i11 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = self;
                    o2 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "uid";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o3);
                    i3 = api.e.f.x7;
                    o3 = ((api.android.view.View) o2).findViewById(i3);
                    o13 = o3;
                    o13 = bridge.Runtime.cast(o13, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i3 = api.e.f.Y0;
                    o3 = ((api.android.view.View) o2).findViewById(i3);
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    i3 = api.e.f.E9;
                    o3 = ((api.android.view.View) o2).findViewById(i3);
                    o7 = o3;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i3 = api.e.f.F0;
                    o3 = ((api.android.view.View) o2).findViewById(i3);
                    o8 = o3;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i3 = api.e.f.G0;
                    o14 = ((api.android.view.View) o2).findViewById(i3);
                    i3 = api.e.f.Q5;
                    o3 = ((api.android.view.View) o2).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i5 = api.e.f.R5;
                    o15 = ((api.android.view.View) o2).findViewById(i5);
                    i5 = api.e.f.H7;
                    o5 = ((api.android.view.View) o2).findViewById(i5);
                    o9 = o5;
                    o9 = bridge.Runtime.cast(o9, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
                    i5 = api.e.f.I7;
                    o16 = ((api.android.view.View) o2).findViewById(i5);
                    i5 = api.e.f.Q3;
                    o5 = ((api.android.view.View) o2).findViewById(i5);
                    o10 = o5;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII.class);
                    i5 = api.e.f.d1;
                    o5 = ((api.android.view.View) o2).findViewById(i5);
                    o17 = o5;
                    o17 = bridge.Runtime.cast(o17, api.android.widget.TextView.class);
                    i5 = api.e.f.c1;
                    o5 = ((api.android.view.View) o2).findViewById(i5);
                    o12 = o5;
                    o12 = bridge.Runtime.cast(o12, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i5 = api.e.f.z9;
                    o5 = ((api.android.view.View) o2).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    i6 = api.e.f.m9;
                    o6 = ((api.android.view.View) o2).findViewById(i6);
                    o6 = bridge.Runtime.cast(o6, api.android.widget.TextView.class);
                    i1 = api.e.f.i7;
                    o18 = ((api.android.view.View) o2).findViewById(i1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).getVm();
                    o1 = ((api.I2.AppDetailsViewModel) o1).getConfigurationLiveData();
                    o19 = o3;
                    o3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    i20 = i0;
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b.$allocate();
                    i21 = i20;
                    o20 = o0;
                    o22 = o1;
                    o1 = self;
                    o2 = view;
                    i11 = i21;
                    o23 = o3;
                    o3 = o19;
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, o12, o13, o14, o15, o16, o17, o18);
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$c.$allocate();
                    o1 = o20;
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$c) o0).$init(o1);
                    o1 = o22;
                    o2 = o23;
                    ((api.g5.RealTimeLiveData) o1).observe(o2, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).getVm();
                    i1 = i21;
                    ((api.I2.AppDetailsViewModel) o0).q(i1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment) self).getVm();
                    i1 = 1;
                    i3 = 0;
                    o3 = null;
                    o2 = self;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o2, o0, o3, i1, o3);
                    return;
                case 2:
                    o2 = o11;
                    i3 = 0;
                    o3 = null;
                    i0 = 0;
                    o0 = null;
                    i1 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o2, i0, o3, i1, o3);
                    return;
            }
        }
    }

    /** p0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;ZZLjava/lang/Integer;)V */
    public static void p0(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j) o0).$init(arg1, arg3);
                    o1 = api.java.lang.Boolean.valueOf(arg2);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    oA3 = api.X4.ViewColorStrategyExtensions.j(arg3);
                    api.X4.ViewColorStrategyExtensions.h(arg1, oA3);
                    oA3 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$i) oA3).$init(o0, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(arg2, oA3);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Integer) arg4).intValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).setMiddleNote(arg2);
                case 2:
                    oA2 = api.W1.r.$allocate();
                    ((api.W1.r) oA2).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(oA2);
                    return;
            }
        }
    }

    /** r0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZLjava/lang/CharSequence;)V */
    public static void r0(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.e.e.k;
                    block = 3; continue;
                case 2:
                    i0 = api.e.e.l;
                case 3:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.p5.StartImage$a.a(arg1, i0, i3, i1, o2);
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$k) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(arg2, o0);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNote2(arg3);
                case 5:
                    return;
            }
        }
    }

    /** s0(Ljava/lang/String;Landroid/view/View;)V */
    public static void s0(Object self, Object appName, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l) o4).$init(appName, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset to default dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** t0(LI2/i$c;Landroid/view/View;)V */
    public static void t0(Object self, Object appInfo, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (appInfo != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o3 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o3).$init();
                    o0 = "";
                    ((api.kotlin.jvm.internal.Ref$G) o3).e = o0;
                    o0 = ((api.I2.AppDetailsViewModel$c) appInfo).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Show technical information for current application. Package name: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o7 = ((api.java.lang.StringBuilder) o1).$toString();
                    o8 = api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m.$allocate();
                    o0 = o8;
                    o1 = self;
                    o2 = appInfo;
                    o4 = o6;
                    ((api.com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m) o0).$init(o1, o2, o3, o4, o5);
                    i5 = 4;
                    iA1 = 0;
                    appInfo = null;
                    i2 = 0;
                    o2 = null;
                    o0 = o6;
                    o1 = o7;
                    o3 = sourceView;
                    o4 = o8;
                    o6 = appInfo;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }
}
