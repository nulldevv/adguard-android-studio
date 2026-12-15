package lowered.com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) */
public final class ImportSettingsByLinkFragment {
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object localization;
    /** Le7/g; */
    public Object threading;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Landroid/widget/ProgressBar; */
    public Object progressBar;
    /** Landroid/widget/Button; */
    public Object button;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$r) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ImportSettingsByLinkViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).localization = o0;
        o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$o) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).threading = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).subscriptions = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.a0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Lm0/a;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.d0(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z */
    public static int D(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).T(arg2);
        return iA0;
    }

    /** E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).U(arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).V(arg2);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Landroid/widget/Button; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).button;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Landroid/widget/ProgressBar; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).progressBar;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Lm3/N; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).getThreading();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)LI2/L; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).getVm();
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LP1/v0;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).Z(arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Z)V */
    public static void L(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).b0(arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/Button;Landroid/view/View;Landroid/widget/ProgressBar;LI2/L$f;)V */
    public static void M(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).f0(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void N(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).g0();
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void O(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).h0();
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void P(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).i0();
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void Q(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).j0();
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void R(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).k0();
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/util/List;)Ljava/lang/String; */
    public static Object S(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).l0(arg2);
        return arg1;
    }

    /** W()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** X()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** a0(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Lm0/a;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$dataToImport";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = 1;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).b0(iA2);
        arg1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) arg1).getVm();
        ((api.I2.ImportSettingsByLinkViewModel) arg1).e(arg2);
        return;
    }

    /** T([LI2/L$d;)Z */
    public static int T(Object self, Object settings) throws Throwable {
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

    /** U(Ljava/lang/StringBuilder;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "\n";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return;
    }

    /** V(Ljava/lang/StringBuilder;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ": ";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return;
    }

    /** Y()LI2/L; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ImportSettingsByLinkViewModel.class);
        return o0;
    }

    /** Z(LP1/v0;)V */
    public static void Z(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getVm();
        event = ((api.P1.SettingsNavigationEvents$v0) event).a();
        ((api.I2.ImportSettingsByLinkViewModel) o0).l(event);
        event = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getBus();
        o0 = api.P1.SettingsNavigationEvents$v0.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) event).d(o0);
        return;
    }

    /** b0(Z)V */
    public static void b0(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) o0).button;
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o3 = "button";
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o3 = o4;
                case 2:
                    i5 = enabled ^ 1;
                    ((api.android.view.View) o3).setEnabled(i5);
                    o3 = "progressBar";
                    if (enabled == 0) { block = 7; continue; }
                case 3:
                    o5 = api.h5.Animation.a;
                    o6 = new api.android.view.View[i1];
                    o7 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) o0).progressBar;
                    if (o7 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    block = 6; continue;
                case 5:
                    o4 = o7;
                case 6:
                    o8 = new api.android.view.View[i2];
                    ((Object[]) o8)[i1] = o4;
                    i11 = 26;
                    i12 = 0;
                    o12 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    api.h5.Animation.r(o5, o6, i7, o8, i9, o10, i11, o12);
                    block = 11; continue;
                case 7:
                    o13 = api.h5.Animation.a;
                    o5 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) o0).progressBar;
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    block = 10; continue;
                case 9:
                    o4 = o5;
                case 10:
                    o14 = new api.android.view.View[i2];
                    ((Object[]) o14)[i1] = o4;
                    o1 = new api.android.view.View[i1];
                    i19 = 26;
                    i20 = 0;
                    o20 = null;
                    i15 = 0;
                    o15 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    o16 = o1;
                    api.h5.Animation.r(o13, o14, i15, o16, i17, o18, i19, o20);
                case 11:
                    return;
            }
        }
    }

    /** c0(Lm0/a;Landroid/widget/Button;Landroid/view/View;)V */
    public static void c0(Object self, Object dataToImport, Object button, Object progressBar) throws Throwable {
        progressBar = api.P1.x0.$allocate();
        ((api.P1.x0) progressBar).$init(self, dataToImport);
        ((api.android.view.View) button).setOnClickListener(progressBar);
        return;
    }

    /** e0(Landroidx/recyclerview/widget/RecyclerView;LI2/L$f;)LN4/Q; */
    public static Object e0(Object self, Object recyclerView, Object settingsConfiguration) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h) o0).$init(recyclerView, self, settingsConfiguration);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** f0(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/Button;Landroid/view/View;Landroid/widget/ProgressBar;LI2/L$f;)V */
    public static void f0(Object self, Object preloader, Object recyclerView, Object button, Object collapsingView, Object progressBar, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.h5.Animation.a;
        i1 = 3;
        o2 = new api.android.view.View[i1];
        i1 = 0;
        o1 = null;
        ((Object[]) o2)[i1] = recyclerView;
        i1 = 1;
        ((Object[]) o2)[i1] = button;
        i1 = 2;
        ((Object[]) o2)[i1] = collapsingView;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = preloader;
        api.h5.Animation.q(o0, o1, o2, o3, i4, o5);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).e0(recyclerView, configuration);
        preloader = ((api.I2.ImportSettingsByLinkViewModel$f) configuration).f();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).c0(preloader, button, progressBar);
        return;
    }

    /** g0()V */
    public static void g0(Object self) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Https filtering is enabled but no CA cert found";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Failed to import settings";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** i0()V */
    public static void i0(Object self) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Settings were successfully imported";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Certificate wasn\'t installed";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** k0()V */
    public static void k0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(o1, o2, i3, o4, i5, o6);
                    block = 8; continue;
                case 2:
                    try {
                        o7 = api.g5.Navigation.a;
                        o8 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                        if (o8 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o9 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
                        i14 = 60;
                        i15 = 0;
                        o15 = null;
                        i10 = 0;
                        o10 = null;
                        i11 = 0;
                        o11 = null;
                        i12 = 0;
                        o12 = null;
                        i13 = 0;
                        o13 = null;
                        api.g5.Navigation.x(o7, o8, o9, o10, o11, o12, i13, i14, o15);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.zk;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                case 8:
                    return;
            }
        }
    }

    /** l0(Ljava/util/List;)Ljava/lang/String; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    o2 = ((api.C.Extension) o1).d();
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getLocalization();
                    o2 = ((api.C.ExtensionMeta) o2).g(o3);
                    o1 = ((api.C.Extension) o1).d();
                    o3 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getLocalization();
                    o1 = ((api.C.ExtensionMeta) o1).f(o3);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\n";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    iA3 = 123;
                    if (requestCode == iA3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    requestCode = -1;
                    if (resultCode == requestCode) { block = 6; continue; }
                case 3:
                    if (resultCode == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).j0();
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getBus();
                    oA2 = api.J.CheckHttpsCaEvent.a;
                    data = api.J.CheckHttpsCaEvent.class;
                    data = api.kotlin.jvm.internal.Reflection.b(data);
                    ((api.m3.Bus$e) oA1).a(data, oA2);
                    oA1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getThreading();
                    oA1 = ((api.m3.Threading) oA1).getBackground();
                    oA2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d) oA2).$init(self);
                    ((api.m3.WorkExecutor$P) oA1).d(oA2);
                case 7:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.Z0;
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
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).subscriptions;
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
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).subscriptions;
                    o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getBus();
                    o5 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$e) o5).$init(self);
                    o1 = api.P1.SettingsNavigationEvents$v0.class;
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
                    i1 = api.e.f.Y5;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).button = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i3 = api.e.f.y7;
                    o3 = ((api.android.view.View) view).findViewById(i3);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ProgressBar.class);
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).progressBar = o3;
                    i2 = api.e.f.n1;
                    view = ((api.android.view.View) view).findViewById(i2);
                    if (view == null) { block = 2; continue; }
                case 1:
                    o2 = api.P1.w0.$allocate();
                    ((api.P1.w0) o2).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o2);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getVm();
                    view = ((api.I2.ImportSettingsByLinkViewModel) view).getLiveData();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$f) o3).$init(self, savedInstanceState, o0, o1);
                    savedInstanceState = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$g) savedInstanceState).$init(o3);
                    ((api.g5.RealTimeLiveData) view).observe(o2, savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment) self).getVm();
                    iA2 = 0;
                    savedInstanceState = null;
                    ((api.I2.ImportSettingsByLinkViewModel) view).l(savedInstanceState);
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    iA2 = api.e.f.l2;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA2);
                    savedInstanceState = api.f7.q.e(savedInstanceState);
                    savedInstanceState = api.e7.Tuples$t.a(view, savedInstanceState);
                    savedInstanceState = api.f7.L.e(savedInstanceState);
                    i0 = api.e.f.z9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = api.e.f.m9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o2};
                    o0 = api.f7.q.p(o0);
                    view = api.e7.Tuples$t.a(view, o0);
                    view = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).i(savedInstanceState, view);
                    return;
            }
        }
    }
}
