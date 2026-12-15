package lowered.com.adguard.android.ui.fragment.tv;

/** TvAboutLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) */
public final class TvAboutLicenseFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$a; */
    public static Object x;
    /** LF2/a; */
    public static Object y;
    /** Lm6/g; */
    public Object links;
    /** Lm6/g; */
    public Object localization;
    /** Lm6/g; */
    public Object l;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Landroid/widget/TextView; */
    public Object summary;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object buyAdguard;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object alreadyPurchased;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object upgrade;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object refreshStatus;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object bindLicense;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object reset;
    /** LY3/a; */
    public Object snack;
    /** Ly4/c; */
    public Object focusedViewHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.x = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$o) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$p) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).localization = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$q) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$r) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$s) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvAboutLicenseViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$t) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$u) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).l = o0;
        o0 = api.y4.WeakHolder.$allocate();
        i2 = 1;
        ((api.y4.WeakHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).focusedViewHolder = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void A(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).g0();
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).h0(arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).i0(arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$a;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).l0(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void E(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).m0();
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$e;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).n0(arg2);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$f;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).o0(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$g;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).p0(arg2);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).q0(arg2);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$h;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).r0(arg2);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void K(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).s0();
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).t0(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void M(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).x0();
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void N(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).y0();
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).z0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).A0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void Q(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).D0();
        return;
    }

    /** b0()LB4/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).localization;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.Localization.class);
        return o0;
    }

    /** k0(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void k0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).focusedViewHolder;
        ((api.y4.WeakHolder) arg1).b(arg3);
        api.kotlin.jvm.internal.Intrinsics.c(arg3);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg3);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.v0(arg1, arg2, arg3);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.k0(arg1, arg2, arg3);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).alreadyPurchased;
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).bindLicense;
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).buyAdguard;
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).preloader;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).refreshStatus;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).reset;
        return arg1;
    }

    /** u0(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void u0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "";
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg3 = null;
                case 4:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).t0(arg2, arg3);
                    return;
            }
        }
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)LY3/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).snack;
        return arg1;
    }

    /** v0(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void v0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.b;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "BIND_LICENSE_URL";
                    ((api.android.os.Bundle) o6).putSerializable(arg1, arg2);
                    arg1 = api.m6.Unit.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "bind license";
                    i5 = 0;
                    o5 = null;
                    o7 = arg3;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).upgrade;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lb2/a; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).getVm();
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V */
    public static void y(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).d0();
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) arg1).f0(arg2);
        return;
    }

    /** A0(Landroid/view/View;)V */
    public static void A0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    i3 = api.e.g.F;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "upgrade license";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = sourceView;
                    api.G3.TvDialog$d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** B0(LH0/i$m;)I */
    public static int B0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.j.S3;
                    block = 9; continue;
                case 3:
                    iA1 = api.e.j.R3;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.j.Q3;
                    block = 9; continue;
                case 5:
                    iA1 = api.e.j.W3;
                    block = 9; continue;
                case 6:
                    iA1 = api.e.j.T3;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.j.V3;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.j.U3;
                case 9:
                    return iA1;
            }
        }
    }

    /** C0(LH0/i$r;)I */
    public static int C0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$b.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.j.S3;
                    block = 9; continue;
                case 3:
                    iA1 = api.e.j.R3;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.j.Q3;
                    block = 9; continue;
                case 5:
                    iA1 = api.e.j.W3;
                    block = 9; continue;
                case 6:
                    iA1 = api.e.j.T3;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.j.V3;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.j.U3;
                case 9:
                    return iA1;
            }
        }
    }

    /** D0()V */
    public static void D0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).focusedViewHolder;
                    o0 = ((api.y4.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).focusedViewHolder;
                    o0 = ((api.y4.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 13; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
                    block = 13; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
                    block = 13; continue;
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    i1 = ((api.android.view.View) o0).requestFocus();
                    o1 = api.A2.BooleanExtensions.b(i1);
                    if (o1 != null) { block = 17; continue; }
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$v.e;
                    api.T3.ListenerExtensions.b(o0, o1);
                    o0 = api.m6.Unit.a;
                case 17:
                    return;
            }
        }
    }

    /** R(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;I)Landroid/text/SpannableStringBuilder; */
    public static Object R(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.android.text.SpannableString.$allocate();
                    ((api.android.text.SpannableString) o0).$init(arg2);
                    o1 = api.android.text.style.ForegroundColorSpan.$allocate();
                    ((api.android.text.style.ForegroundColorSpan) o1).$init(arg3);
                    iA2 = ((api.java.lang.CharSequence) arg2).length();
                    arg3 = 33;
                    i2 = 0;
                    o2 = null;
                    ((api.android.text.SpannableString) o0).setSpan(o1, i2, iA2, arg3);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(o0);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** S(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/text/SpannableStringBuilder; */
    public static Object S(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 8; continue; }
                case 3:
                    if (arg3 == null) { block = 8; continue; }
                case 4:
                    i1 = api.e.j.J3;
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    block = 7; continue;
                case 6:
                    iA3 = 2;
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, iA3);
                    arg2 = ((api.android.content.Context) o0).getString(i1, arg2);
                    iA3 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, iA3);
                case 7:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                case 8:
                    return arg1;
            }
        }
    }

    /** T(Landroid/text/SpannableStringBuilder;LH0/i$q;)Landroid/text/SpannableStringBuilder; */
    public static Object T(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$b.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA2 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA2 != i0) { block = 3; continue; }
                case 2:
                    i3 = api.e.j.Z3;
                    o4 = new api.java.lang.Object[i1];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o2, i3, o4, o5, i6, o7);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    block = 5; continue;
                case 3:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA2 = api.e.j.N3;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA2;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o0, i1, o2, o3, i4, o5);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    return arg1;
            }
        }
    }

    /** U(Landroid/text/SpannableStringBuilder;Landroid/content/Context;LH0/i$l;)Landroid/text/SpannableStringBuilder; */
    public static Object U(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.H0.PlusState$l$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 14; continue;
                case 2:
                    i0 = (arg3 instanceof api.H0.PlusState$l$c ? 1 : 0);
                    i1 = 63;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o4 = "append(...)";
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    i0 = api.e.j.Y3;
                    o5 = api.f2.DateFormatter.a;
                    arg3 = bridge.Runtime.cast(arg3, api.H0.PlusState$l$c.class);
                    arg3 = ((api.H0.PlusState$l$c) arg3).a();
                    o6 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y;
                    o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getLocalization();
                    o8 = api.f2.DateFormatStrategy.Date;
                    arg3 = ((api.f2.DateFormatter) o5).b(arg3, o6, o7, o8);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg3 = api.java.util.Arrays.copyOf$2(arg3, i3);
                    arg2 = ((api.android.content.Context) arg2).getString(i0, arg3);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i1);
                case 6:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(o2);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o4);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    block = 14; continue;
                case 7:
                    i0 = (arg3 instanceof api.H0.PlusState$l$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i6 = api.e.j.M3;
                    iA2 = 0;
                    arg2 = null;
                    o7 = new api.java.lang.Object[iA2];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(o5, i6, o7, o8, i9, o10);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o4);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    block = 14; continue;
                case 9:
                    i0 = (arg3 instanceof api.H0.PlusState$l$d ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 10:
                    i0 = api.e.j.O3;
                    o5 = api.f2.DateFormatter.a;
                    arg3 = bridge.Runtime.cast(arg3, api.H0.PlusState$l$d.class);
                    arg3 = ((api.H0.PlusState$l$d) arg3).a();
                    o6 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y;
                    o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getLocalization();
                    o8 = api.f2.DateFormatStrategy.Date;
                    arg3 = ((api.f2.DateFormatter) o5).b(arg3, o6, o7, o8);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg3 = api.java.util.Arrays.copyOf$2(arg3, i3);
                    arg2 = ((api.android.content.Context) arg2).getString(i0, arg3);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i1);
                case 13:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(o2);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o4);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                case 14:
                    return arg1;
                case 15:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V(Landroid/text/SpannableStringBuilder;Ljava/util/Date;)Landroid/text/SpannableStringBuilder; */
    public static Object V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = api.e.j.K3;
                    o2 = api.f2.DateFormatter.a;
                    o3 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getLocalization();
                    o5 = api.f2.DateFormatStrategy.Date;
                    arg2 = ((api.f2.DateFormatter) o2).b(arg2, o3, o4, o5);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    block = 5; continue;
                case 4:
                    i2 = 1;
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, i2);
                    arg2 = ((api.android.content.Context) o0).getString(i1, arg2);
                    i1 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i1);
                case 5:
                    i1 = api.e.b.i;
                    i0 = api.B2.ColorExtensions.a(o0, i1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).R(arg1, arg2, i0);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    return arg1;
            }
        }
    }

    /** W(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Landroid/text/SpannableStringBuilder; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i1 = api.e.j.L3;
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    block = 7; continue;
                case 6:
                    i2 = 1;
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, i2);
                    arg2 = ((api.android.content.Context) o0).getString(i1, arg2);
                    i0 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 7:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Landroid/text/SpannableStringBuilder; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i1 = api.e.j.P3;
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    block = 7; continue;
                case 6:
                    i2 = 1;
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, i2);
                    arg2 = ((api.android.content.Context) o0).getString(i1, arg2);
                    i0 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 7:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    return arg1;
            }
        }
    }

    /** Y(Landroid/text/SpannableStringBuilder;Ljava/util/Date;)Landroid/text/SpannableStringBuilder; */
    public static Object Y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i1 = api.e.j.Y3;
                    o2 = api.f2.DateFormatter.a;
                    o3 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment.y;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getLocalization();
                    o5 = api.f2.DateFormatStrategy.Date;
                    arg2 = ((api.f2.DateFormatter) o2).b(arg2, o3, o4, o5);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    block = 7; continue;
                case 6:
                    i2 = 1;
                    arg2 = api.java.util.Arrays.copyOf$2(arg2, i2);
                    arg2 = ((api.android.content.Context) o0).getString(i1, arg2);
                    i0 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i0);
                case 7:
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = api.A2.SpannableStringBuilderExtensions.a(arg1);
                    return arg1;
            }
        }
    }

    /** Z()[Landroid/view/View; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).alreadyPurchased;
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o8 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).preloader;
        i9 = 9;
        o9 = new api.android.view.View[i9];
        i10 = 0;
        o10 = null;
        ((Object[]) o9)[i10] = o0;
        i0 = 1;
        ((Object[]) o9)[i0] = o1;
        i0 = 2;
        ((Object[]) o9)[i0] = o2;
        i0 = 3;
        ((Object[]) o9)[i0] = o3;
        i0 = 4;
        ((Object[]) o9)[i0] = o4;
        i0 = 5;
        ((Object[]) o9)[i0] = o5;
        i0 = 6;
        ((Object[]) o9)[i0] = o6;
        i0 = 7;
        ((Object[]) o9)[i0] = o7;
        i0 = 8;
        ((Object[]) o9)[i0] = o8;
        return o9;
    }

    /** a0()Ls1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).links;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.Links.class);
        return o0;
    }

    /** c0()Lb2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).l;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvAboutLicenseViewModel.class);
        return o0;
    }

    /** d0()V */
    public static void d0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.c4.Navigation.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "activation_type_key";
                    o4 = api.P1.ActivationStrategy.License;
                    ((api.android.os.Bundle) o3).putSerializable(o2, o4);
                    o2 = api.m6.Unit.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvSuccessLicenseOrTrialActivationActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getVm();
        o0 = ((api.b2.TvAboutLicenseViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$c) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$d) o3).$init(o2);
        ((api.c4.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** f0(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void f0(Object self, Object expiredType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c4.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "expired_type_key";
                    ((api.android.os.Bundle) o3).putSerializable(o2, expiredType);
                    expiredType = api.m6.Unit.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    expiredType = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (expiredType == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) expiredType).finish();
                case 2:
                    return;
            }
        }
    }

    /** g0()V */
    public static void g0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c4.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvAuthActivity.class;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) o0).finish();
                case 2:
                    return;
            }
        }
    }

    /** h0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isFocused();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).clearFocus();
                case 2:
                    i1 = api.e.b.d;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitleColorByAttr(i1);
                    i1 = api.e.b.d;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummaryColorByAttr(i1);
                    i1 = api.e.b.d;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleNoteColorByAttr(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg1).requestFocus();
                case 4:
                    return;
            }
        }
    }

    /** i0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void i0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.e.b.e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitleColorByAttr(i0);
        i0 = api.e.b.e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummaryColorByAttr(i0);
        i0 = api.e.b.e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleNoteColorByAttr(i0);
        return;
    }

    /** j0(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.G1.e.$allocate();
        ((api.G1.e) o0).$init(self, arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }

    /** l0(Lb2/a$c$c$a;)V */
    public static void l0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        o0 = api.d4.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Z();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
        i7 = 5;
        o7 = new api.android.view.View[i7];
        i8 = 0;
        o8 = null;
        ((Object[]) o7)[i8] = o2;
        i2 = 1;
        ((Object[]) o7)[i2] = o3;
        i2 = 2;
        ((Object[]) o7)[i2] = o4;
        i2 = 3;
        ((Object[]) o7)[i2] = o5;
        i2 = 4;
        ((Object[]) o7)[i2] = o6;
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$e) o5).$init(self, state);
        i6 = 2;
        iA1 = 0;
        state = null;
        i2 = 0;
        o2 = null;
        i4 = 1;
        o3 = o7;
        o7 = state;
        api.d4.Animation.p(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** m0()V */
    public static void m0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$f) o1).$init(self);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).j0(o0, o1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).alreadyPurchased;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$g) o1).$init(self);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).j0(o0, o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$h) o1).$init(self);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).j0(o0, o1);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$i) o1).$init(self);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).j0(o0, o1);
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j) o1).$init(self);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).j0(o0, o1);
                case 10:
                    return;
            }
        }
    }

    /** n0(Lb2/a$c$c$e;)V */
    public static void n0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.d4.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Z();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        i8 = 6;
        o8 = new api.android.view.View[i8];
        i9 = 0;
        o9 = null;
        ((Object[]) o8)[i9] = o2;
        i2 = 1;
        ((Object[]) o8)[i2] = o3;
        i2 = 2;
        ((Object[]) o8)[i2] = o4;
        i2 = 3;
        ((Object[]) o8)[i2] = o5;
        i2 = 4;
        ((Object[]) o8)[i2] = o6;
        i2 = 5;
        ((Object[]) o8)[i2] = o7;
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$k) o5).$init(self, state);
        i6 = 2;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 1;
        o3 = o8;
        api.d4.Animation.p(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** o0(Lb2/a$c$c$f;)V */
    public static void o0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.d4.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Z();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        i8 = 6;
        o8 = new api.android.view.View[i8];
        i9 = 0;
        o9 = null;
        ((Object[]) o8)[i9] = o2;
        i2 = 1;
        ((Object[]) o8)[i2] = o3;
        i2 = 2;
        ((Object[]) o8)[i2] = o4;
        i2 = 3;
        ((Object[]) o8)[i2] = o5;
        i2 = 4;
        ((Object[]) o8)[i2] = o6;
        i2 = 5;
        ((Object[]) o8)[i2] = o7;
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$l) o5).$init(self, state);
        i6 = 2;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 1;
        o3 = o8;
        api.d4.Animation.p(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.F;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Y3.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack = o0;
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        ((api.G1.TvFocusableNavigationFragment) self).$parent$onStart();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getVm();
        ((api.b2.TvAboutLicenseViewModel) o0).j();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.F1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title = savedInstanceState;
                    iA2 = api.e.e.z1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary = savedInstanceState;
                    iA2 = api.e.e.e1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).preloader = savedInstanceState;
                    iA2 = api.e.e.O;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard = savedInstanceState;
                    iA2 = api.e.e.D;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).alreadyPurchased = savedInstanceState;
                    iA2 = api.e.e.Y1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade = savedInstanceState;
                    iA2 = api.e.e.p1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset = savedInstanceState;
                    iA2 = api.e.e.n1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus = savedInstanceState;
                    iA2 = api.e.e.K;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense = savedInstanceState;
                    iA2 = api.e.e.j1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    o1 = view;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.c4.QRCodeGenerator.a;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).getLinks();
                    o2 = ((api.s1.Links) view).q();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).e0();
                    return;
            }
        }
    }

    /** p0(Lb2/a$c$c$g;)V */
    public static void p0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.d4.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Z();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        i8 = 6;
        o8 = new api.android.view.View[i8];
        i9 = 0;
        o9 = null;
        ((Object[]) o8)[i9] = o2;
        i2 = 1;
        ((Object[]) o8)[i2] = o3;
        i2 = 2;
        ((Object[]) o8)[i2] = o4;
        i2 = 3;
        ((Object[]) o8)[i2] = o5;
        i2 = 4;
        ((Object[]) o8)[i2] = o6;
        i2 = 5;
        ((Object[]) o8)[i2] = o7;
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m) o5).$init(self, state);
        i6 = 2;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 1;
        o3 = o8;
        api.d4.Animation.p(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** q0(Lb2/a$c$c;)V */
    public static void q0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i3 = api.e.j.X3;
                    o3 = ((api.androidx.fragment.app.Fragment) self).getString(i3);
                    block = 20; continue;
                case 6:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$f ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = state;
                    o3 = bridge.Runtime.cast(o3, api.b2.TvAboutLicenseViewModel$c$c$f.class);
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$f) o3).h();
                    i3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).C0(o3);
                    o3 = ((api.androidx.fragment.app.Fragment) self).getString(i3);
                    block = 20; continue;
                case 8:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$g ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = state;
                    o3 = bridge.Runtime.cast(o3, api.b2.TvAboutLicenseViewModel$c$c$g.class);
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$g) o3).h();
                    i3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).C0(o3);
                    o3 = ((api.androidx.fragment.app.Fragment) self).getString(i3);
                    block = 20; continue;
                case 10:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$e ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = state;
                    o3 = bridge.Runtime.cast(o3, api.b2.TvAboutLicenseViewModel$c$c$e.class);
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$e) o3).g();
                    i3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).B0(o3);
                    o3 = ((api.androidx.fragment.app.Fragment) self).getString(i3);
                    block = 20; continue;
                case 12:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$a ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    i3 = api.e.j.U3;
                    o3 = ((api.androidx.fragment.app.Fragment) self).getString(i3);
                    block = 20; continue;
                case 14:
                    o3 = api.b2.TvAboutLicenseViewModel$c$c$b.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(state, o3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    o3 = api.b2.TvAboutLicenseViewModel$c$c$c.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(state, o3);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o3 = api.b2.TvAboutLicenseViewModel$c$c$d.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(state, o3);
                    if (i3 == 0) { block = 41; continue; }
                case 19:
                    o3 = o2;
                case 20:
                    ((api.android.widget.TextView) o1).setText(o3);
                case 21:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    block = 39; continue;
                case 23:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    o0 = api.A2.SpannableStringBuilderExtensions.a(o0);
                    state = bridge.Runtime.cast(state, api.b2.TvAboutLicenseViewModel$c$c$h.class);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) state).getExpirationDate();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Y(o0, o2);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) state).getLicenseDeviceCount();
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) state).getLicenseMaxDeviceCount();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).S(o0, o2, o3);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) state).getLicenseKeyOwner();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).X(o0, o2);
                    state = ((api.b2.TvAboutLicenseViewModel$c$c$h) state).getLicenseKey();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).W(o0, state);
                    block = 38; continue;
                case 25:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$f ? 1 : 0);
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    state = bridge.Runtime.cast(state, api.b2.TvAboutLicenseViewModel$c$c$f.class);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).b();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).T(o0, o2);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).c();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Y(o0, o2);
                    i2 = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).d();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).g();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).S(o0, o2, o3);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).f();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).X(o0, o2);
                    state = ((api.b2.TvAboutLicenseViewModel$c$c$f) state).e();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).W(o0, state);
                    block = 38; continue;
                case 27:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$g ? 1 : 0);
                    if (i3 == 0) { block = 29; continue; }
                case 28:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    state = bridge.Runtime.cast(state, api.b2.TvAboutLicenseViewModel$c$c$g.class);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).b();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).T(o0, o2);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).g();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).V(o0, o2);
                    i2 = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).f();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).S(o0, o2, o3);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).e();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).X(o0, o2);
                    state = ((api.b2.TvAboutLicenseViewModel$c$c$g) state).d();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).W(o0, state);
                    block = 38; continue;
                case 29:
                    i3 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$e ? 1 : 0);
                    if (i3 == 0) { block = 31; continue; }
                case 30:
                    o2 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o2).$init();
                    state = bridge.Runtime.cast(state, api.b2.TvAboutLicenseViewModel$c$c$e.class);
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$e) state).b();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).U(o2, o0, o3);
                    i2 = ((api.b2.TvAboutLicenseViewModel$c$c$e) state).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.b2.TvAboutLicenseViewModel$c$c$e) state).f();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).S(o0, o2, o3);
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$e) state).e();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).X(o0, o2);
                    state = ((api.b2.TvAboutLicenseViewModel$c$c$e) state).d();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).W(o0, state);
                    block = 38; continue;
                case 31:
                    i0 = (state instanceof api.b2.TvAboutLicenseViewModel$c$c$a ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    state = bridge.Runtime.cast(state, api.b2.TvAboutLicenseViewModel$c$c$a.class);
                    state = ((api.b2.TvAboutLicenseViewModel$c$c$a) state).a();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).W(o0, state);
                    block = 38; continue;
                case 33:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    block = 38; continue;
                case 35:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (i0 == 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$d.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (iA1 == 0) { block = 40; continue; }
                case 38:
                    ((api.android.widget.TextView) o1).setText(o2);
                case 39:
                    return;
                case 40:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 41:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
            }
        }
    }

    /** r0(Lb2/a$c$c$h;)V */
    public static void r0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.d4.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).Z();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).title;
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).summary;
        o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
        o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).alreadyPurchased;
        o6 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
        o7 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
        i8 = 6;
        o8 = new api.android.view.View[i8];
        i9 = 0;
        o9 = null;
        ((Object[]) o8)[i9] = o2;
        i2 = 1;
        ((Object[]) o8)[i2] = o3;
        i2 = 2;
        ((Object[]) o8)[i2] = o4;
        i2 = 3;
        ((Object[]) o8)[i2] = o5;
        i2 = 4;
        ((Object[]) o8)[i2] = o6;
        i2 = 5;
        ((Object[]) o8)[i2] = o7;
        o5 = api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n) o5).$init(self, state);
        i6 = 2;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 1;
        o3 = o8;
        api.d4.Animation.p(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).w0();
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).m0();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).buyAdguard;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).alreadyPurchased;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).refreshStatus;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    o4 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).upgrade;
                    o5 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).reset;
                    o0 = new api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI[] {(api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o1, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o2, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o3, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o4, (api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o5};
                    o0 = api.n6.q.p(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).h0(o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** t0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void t0(Object self, Object licenseKeyOwner, Object bindLicenseUrl) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (licenseKeyOwner != null) { block = 8; continue; }
                case 1:
                    if (bindLicenseUrl != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    if (licenseKeyOwner == null) { block = 5; continue; }
                case 4:
                    api.T3.VisibilityExtensions.c(licenseKeyOwner);
                case 5:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    if (licenseKeyOwner == null) { block = 7; continue; }
                case 6:
                    o0 = api.G1.f.$allocate();
                    ((api.G1.f) o0).$init(self, bindLicenseUrl);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) licenseKeyOwner).setOnClickListener(o0);
                case 7:
                    return;
                case 8:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).bindLicense;
                    if (licenseKeyOwner == null) { block = 10; continue; }
                case 9:
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.T3.VisibilityExtensions.b(licenseKeyOwner, i1, iA2, o0);
                case 10:
                    return;
            }
        }
    }

    /** w0()V */
    public static void w0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.Y3.SnackbarWrapper) o1).a();
                case 4:
                    o1 = api.X3.Snack.$allocate();
                    ((api.X3.Snack) o1).$init(o0);
                    i0 = api.e.j.H3;
                    o0 = ((api.X3.AbstractSnackBuilder) o1).q(i0);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.X3.AbstractSnackBuilder) o0).i(i1);
                    o0 = bridge.Runtime.cast(o0, api.X3.SnackMessageBuilder.class);
                    i2 = api.e.d.l;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.X3.SnackMessageBuilder$a.a(o0, i2, i1, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    o0 = ((api.X3.AbstractSnackBuilder) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Y3.DefaultSnackbarWrapper.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.Y3.SnackbarWrapper) o0).b();
                    o4 = o0;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack = o4;
                    return;
            }
        }
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.Y3.SnackbarWrapper) o1).a();
                case 4:
                    o1 = api.X3.Snack.$allocate();
                    ((api.X3.Snack) o1).$init(o0);
                    i0 = api.e.j.G3;
                    o0 = ((api.X3.AbstractSnackBuilder) o1).q(i0);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    i1 = -2;
                    o0 = ((api.X3.AbstractSnackBuilder) o0).i(i1);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    i1 = api.e.d.m;
                    i2 = 1;
                    o0 = ((api.X3.DefaultSnackBuilder) o0).A(i1, i2);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    o0 = ((api.X3.AbstractSnackBuilder) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Y3.DefaultSnackbarWrapper.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.Y3.SnackbarWrapper) o0).b();
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack = o0;
                    return;
            }
        }
    }

    /** y0()V */
    public static void y0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.Y3.SnackbarWrapper) o1).a();
                case 4:
                    o1 = api.X3.Snack.$allocate();
                    ((api.X3.Snack) o1).$init(o0);
                    i0 = api.e.j.I3;
                    o0 = ((api.X3.AbstractSnackBuilder) o1).q(i0);
                    o0 = bridge.Runtime.cast(o0, api.X3.SnackMessageBuilder.class);
                    i1 = api.e.d.l;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.X3.SnackMessageBuilder$a.a(o0, i1, i2, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.X3.Snack.class);
                    o0 = ((api.X3.AbstractSnackBuilder) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.Y3.DefaultSnackbarWrapper.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.Y3.SnackbarWrapper) o0).b();
                    o4 = o0;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment) self).snack = o4;
                    return;
            }
        }
    }

    /** z0(Landroid/view/View;)V */
    public static void z0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    i3 = api.e.g.D;
                    i7 = 48;
                    i8 = 0;
                    o8 = null;
                    o0 = "reset license";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = sourceView;
                    api.G3.TvDialog$d.d(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return;
            }
        }
    }
}
