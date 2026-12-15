package lowered.com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt (com.adguard.android.ui.fragment.ApplySettingsFragment) */
public final class ApplySettingsFragment {
    /** Lcom/adguard/android/ui/fragment/ApplySettingsFragment$b; */
    public static Object q;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object l;
    /** Le7/g; */
    public Object localization;
    /** LC5/b; */
    public Object stealthModeHolder;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    public boolean shouldNavigateToEula;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$q) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$r) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$s) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ApplySettingsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$t) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$u) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).l = o0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$p) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).localization = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).subscriptions = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void A(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).P();
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).Q(arg2);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LF5/f; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).getLocalization();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LC5/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).stealthModeHolder;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;Landroid/content/Context;)Ljava/lang/String; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).S(arg2, arg3);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LI2/j; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).getVm();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LP1/a;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).U(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LC5/b;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).stealthModeHolder = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V */
    public static void I(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).Z(arg2, arg3, arg4, arg5);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).a0();
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V */
    public static void K(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).b0();
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).c0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).d0(arg2);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).e0(arg2);
        return arg1;
    }

    /** R()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** W(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lj/b;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        arg5 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
        arg5 = "$dataToApply";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
        arg5 = "$recyclerView";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
        arg5 = "$preloader";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
        arg5 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).getVm();
        arg1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).stealthModeHolder;
        ((api.I2.ApplySettingsViewModel) arg5).g(arg2, arg1);
        o0 = api.h5.Animation.a;
        iA0 = 1;
        o1 = new api.android.view.View[iA0];
        iA0 = 0;
        arg1 = null;
        ((Object[]) o1)[iA0] = arg3;
        o3 = new api.android.view.View[] {(api.android.view.View) arg4};
        i6 = 16;
        i7 = 0;
        o7 = null;
        i2 = 1;
        i4 = 1;
        i5 = 0;
        o5 = null;
        api.h5.Animation.r(o0, o1, i2, o3, i4, o5, i6, o7);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).P();
        return;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$l) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Invalid \'apply settings\' configuration";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lj/b;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.W(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.ApplySettingsFragment.X(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z */
    public static int z(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) arg1).O(arg2);
        return iA0;
    }

    /** O([LI2/j$c;)Z */
    public static int O(Object self, Object settings) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(settings);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) settings)[i2];
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).shouldNavigateToEula;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o1 = api.g5.Navigation.a;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.SplashActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.android.app.Activity) o0).finish();
                    block = 4; continue;
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
                case 4:
                    return;
            }
        }
    }

    /** Q(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                case 8:
                    return arg1;
            }
        }
    }

    /** S(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;Landroid/content/Context;)Ljava/lang/String; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.N2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.L2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.M2;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** T()LI2/j; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).l;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ApplySettingsViewModel.class);
        return o0;
    }

    /** U(LP1/a;)V */
    public static void U(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getVm();
        event = ((api.P1.SettingsNavigationEvents$a) event).a();
        ((api.I2.ApplySettingsViewModel) o0).n(event);
        event = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getBus();
        o0 = api.P1.SettingsNavigationEvents$a.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) event).d(o0);
        return;
    }

    /** V(Lj/b;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V */
    public static void V(Object self, Object dataToApply, Object buttonsWrapper, Object recyclerView, Object preloader) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.h1;
                    o0 = ((api.android.view.View) buttonsWrapper).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.P1.b.$allocate();
                    ((api.P1.b) o1).$init(self, dataToApply, recyclerView, preloader);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    iA1 = api.e.f.K1;
                    dataToApply = ((api.android.view.View) buttonsWrapper).findViewById(iA1);
                    dataToApply = bridge.Runtime.cast(dataToApply, api.android.widget.Button.class);
                    if (dataToApply == null) { block = 4; continue; }
                case 3:
                    buttonsWrapper = api.P1.c.$allocate();
                    ((api.P1.c) buttonsWrapper).$init(self);
                    ((api.android.view.View) dataToApply).setOnClickListener(buttonsWrapper);
                case 4:
                    return;
            }
        }
    }

    /** Y(Landroidx/recyclerview/widget/RecyclerView;LI2/j$f;)LN4/Q; */
    public static Object Y(Object self, Object recyclerView, Object settingsConfiguration) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$k) o0).$init(recyclerView, self, settingsConfiguration);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** Z(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V */
    public static void Z(Object self, Object preloader, Object recyclerView, Object buttonsWrapper, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.h5.Animation.a;
        i1 = 2;
        o2 = new api.android.view.View[i1];
        i1 = 0;
        o1 = null;
        ((Object[]) o2)[i1] = recyclerView;
        i1 = 1;
        ((Object[]) o2)[i1] = buttonsWrapper;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = preloader;
        api.h5.Animation.q(o0, o1, o2, o3, i4, o5);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).Y(recyclerView, configuration);
        configuration = ((api.I2.ApplySettingsViewModel$f) configuration).e();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).V(configuration, buttonsWrapper, recyclerView, preloader);
        return;
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$m) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Failed to activate license during settings apply";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c0(Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void c0(Object self, Object selectedItem, Object items, Object getTitle, int dialogTitle, Object sourceView, Object selectItem) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.java.lang.Object) selectedItem).$getClass();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Choice for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " on \'apply settings\' screen";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o8 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$n.$allocate();
                    o2 = o8;
                    i3 = dialogTitle;
                    o4 = items;
                    o5 = selectedItem;
                    o6 = getTitle;
                    o7 = selectItem;
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$n) o2).$init(i3, o4, o5, o6, o7);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    o4 = o8;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** d0(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** e0(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$g.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                case 3:
                    if (iA1 == i0) { block = 12; continue; }
                case 4:
                    i0 = 1;
                    if (iA1 == i0) { block = 11; continue; }
                case 5:
                    i0 = 2;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.Ultimate;
                    block = 13; continue;
                case 11:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.High;
                    block = 13; continue;
                case 12:
                    arg1 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$f.None;
                case 13:
                    return arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.k0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).subscriptions;
                    o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getBus();
                    o5 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$h) o5).$init(self);
                    o1 = api.P1.SettingsNavigationEvents$a.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 1;
                    i3 = 1;
                    i4 = 1;
                    o0 = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) savedInstanceState).add(o0);
                    iA2 = api.e.f.x7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    i1 = api.e.f.J1;
                    view = ((api.android.view.View) view).findViewById(i1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    o2 = "navigate to onboarding";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.os.BaseBundle) o1).getBoolean(o2);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).shouldNavigateToEula = i1;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.os.Bundle) o1).remove(o2);
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getVm();
                    o1 = ((api.I2.ApplySettingsViewModel) o1).getLiveData();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$i) o3).$init(self, savedInstanceState, o0, view);
                    view = api.com.adguard.android.ui.fragment.ApplySettingsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$j) view).$init(o3);
                    ((api.g5.RealTimeLiveData) o1).observe(o2, view);
                    view = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment) self).getVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.I2.ApplySettingsViewModel.o(view, o0, iA2, o0);
                    return;
            }
        }
    }
}
