package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$i) */
public final class HomeFragment$i {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch; */
    public Object mainSwitch;
    public boolean collectiveWorkWithAdGuardVpn;
    /** LJ5/a; */
    public Object stateBox;
    /** LF2/e; */
    public Object pauseCountdownTicker;
    /** Landroid/widget/ImageView; */
    public Object pauseStartButton;
    /** Landroid/widget/TextView; */
    public Object protectionStatus;
    /** Landroid/widget/TextView; */
    public Object protectionConfiguration;
    /** Ljava/util/List; */
    public Object easterEggPhrases;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCheckedChangeListener;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j = arg1;
                    ((api.java.lang.Object) self).$init();
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o10);
                    o1 = api.l5.CompositionSlot.Default;
                    o2 = api.k5.LottieCompositionSpec.$allocate();
                    i3 = api.e.k.d;
                    i4 = api.e.k.c;
                    ((api.k5.LottieCompositionSpec) o2).$init(i3, i4);
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    o2 = api.l5.CompositionSlot.Pause;
                    o3 = api.k5.LottieCompositionSpec.$allocate();
                    i4 = api.e.k.f;
                    i5 = api.e.k.e;
                    ((api.k5.LottieCompositionSpec) o3).$init(i4, i5);
                    o2 = api.e7.Tuples$t.a(o2, o3);
                    o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o2};
                    o2 = api.f7.L.k(o1);
                    o3 = api.k5.SwitchColorScheme.$allocate();
                    o1 = ((api.android.view.View) o10).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    i5 = api.e.b.k;
                    i1 = api.y3.ColorExtensions.a(o1, i5);
                    o5 = ((api.android.view.View) o10).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    i6 = api.e.b.j;
                    i5 = api.y3.ColorExtensions.a(o5, i6);
                    o6 = ((api.android.view.View) o10).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o4);
                    i4 = api.e.b.i;
                    i4 = api.y3.ColorExtensions.a(o6, i4);
                    ((api.k5.SwitchColorScheme) o3).$init(i1, i5, i4);
                    o1 = api.l5.TalkbackSlot.On;
                    o4 = ((api.android.view.View) o10).getContext();
                    i5 = api.e.l.Ub;
                    o4 = ((api.android.content.Context) o4).getString(i5);
                    o1 = api.e7.Tuples$t.a(o1, o4);
                    o4 = api.l5.TalkbackSlot.Off;
                    o5 = ((api.android.view.View) o10).getContext();
                    i6 = api.e.l.Tb;
                    o5 = ((api.android.content.Context) o5).getString(i6);
                    o4 = api.e7.Tuples$t.a(o4, o5);
                    o5 = api.l5.TalkbackSlot.Paused;
                    o6 = ((api.android.view.View) o10).getContext();
                    i7 = api.e.l.Vb;
                    o6 = ((api.android.content.Context) o6).getString(i7);
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o4, (api.e7.Tuples$n) o5};
                    o4 = api.f7.L.k(o1);
                    o7 = api.l5.SwitchAnimationStrategy$a.e;
                    i8 = 24;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o10;
                    api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.x(o1, o2, o3, o4, o5, o6, o7, i8, o9);
                    o1 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).mainSwitch = o10;
                    i0 = api.e.f.p7;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    o3 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    i3 = ((api.I2.HomeViewModel) o3).getPauseProtectionAvailable();
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    api.W4.VisibilityExtensions.b(o2, i5, i3, o4);
                    block = 3; continue;
                case 2:
                    o3 = api.P1.A.$allocate();
                    ((api.P1.A) o3).$init(self, arg1);
                    ((api.android.view.View) o2).setOnClickListener(o3);
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).pauseStartButton = o2;
                    i0 = api.e.f.F7;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    o3 = api.P1.B.$allocate();
                    ((api.P1.B) o3).$init(self);
                    ((api.android.view.View) o2).setOnClickListener(o3);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).protectionStatus = o2;
                    i0 = api.e.f.B7;
                    arg2 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o2 = api.P1.C.$allocate();
                    ((api.P1.C) o2).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).protectionConfiguration = o0;
                    iA2 = api.e.l.lc;
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    i0 = api.e.l.mc;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.l.nc;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.l.oc;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    arg2 = new api.java.lang.Integer[] {(api.java.lang.Integer) arg2, (api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    arg2 = api.f7.q.p(arg2);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).easterEggPhrases = arg2;
                    arg2 = api.com.adguard.android.ui.fragment.HomeFragment$i$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) arg2).$init(arg1, self);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).onCheckedChangeListener = arg2;
                    return;
            }
        }
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i.r(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i.o(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$i.q(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Lkotlin/jvm/functions/Function1; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).onCheckedChangeListener;
        return arg1;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LF2/e; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).pauseCountdownTicker;
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).pauseStartButton;
        return arg1;
    }

    /** g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).protectionConfiguration;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).protectionStatus;
        return arg1;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LJ5/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).stateBox;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/HomeFragment$i;LF2/e;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).pauseCountdownTicker = arg2;
        return;
    }

    /** k(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V */
    public static void k(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).u();
        return;
    }

    /** l(Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V */
    public static void l(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).v(arg2, arg3);
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/widget/TextView;Z)V */
    public static void m(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).x(arg2, arg3);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "this$1";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).stateBox;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    arg1 = ((api.J5.StateBox) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.HomeFragment$l.class);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg3 = api.com.adguard.android.ui.fragment.HomeFragment$i$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) arg3)[iA0];
                    switch (iA0) {
                        case 1: block = 7; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 5; continue;
                        case 14: block = 5; continue;
                        case 15: block = 5; continue;
                        case 16: block = 5; continue;
                        case 17: block = 5; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                    }
                case 4:
                    block = 8; continue;
                case 5:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    arg3 = api.z.EventName.ResumeProtectionClick;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.TelemetryViewModel) arg1).a(arg3, o0);
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.HomeViewModel) arg1).L0();
                    block = 8; continue;
                case 6:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.HomeViewModel) arg1).L0();
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    arg3 = api.z.EventName.PauseProtectionClick;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.TelemetryViewModel) arg1).a(arg3, o0);
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.HomeViewModel) arg1).k0();
                case 8:
                    return;
            }
        }
    }

    /** q(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).u();
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).u();
        return;
    }

    /** n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch; */
    public static Object getMainSwitch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).mainSwitch;
        return o0;
    }

    /** p(Landroid/view/View;LC5/a;)V */
    public static void p(Object self, Object view, Object protectionConfigurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "protectionConfigurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(protectionConfigurationHolder, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).stateBox;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    view = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).t(view, protectionConfigurationHolder);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).stateBox = view;
                case 2:
                    view = ((api.C5.Holder) protectionConfigurationHolder).a();
                    view = bridge.Runtime.cast(view, api.I2.HomeViewModel$m.class);
                    protectionConfigurationHolder = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).stateBox;
                    if (protectionConfigurationHolder == null) { block = 62; continue; }
                case 3:
                    o0 = ((api.I2.HomeViewModel$m) view).a();
                    i1 = (o0 instanceof api.I2.HomeViewModel$f$b ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 4:
                    view = ((api.I2.HomeViewModel$m) view).a();
                    view = bridge.Runtime.cast(view, api.I2.HomeViewModel$f$b.class);
                    view = ((api.I2.HomeViewModel$f$b) view).a();
                    i0 = (view instanceof api.I2.HomeViewModel$f$b$a$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    iA1 = ((api.I2.HomeViewModel$f$b$a) view).a();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingEnabled;
                    block = 8; continue;
                case 7:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingDisabled;
                case 8:
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 9:
                    i0 = (view instanceof api.I2.HomeViewModel$f$b$a$b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    iA1 = ((api.I2.HomeViewModel$f$b$a) view).a();
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled;
                    block = 13; continue;
                case 12:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled;
                case 13:
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 14:
                    i0 = (view instanceof api.I2.HomeViewModel$f$b$a$c ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    iA1 = ((api.I2.HomeViewModel$f$b$a) view).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionEnabled;
                    block = 18; continue;
                case 17:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionDisabled;
                case 18:
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 19:
                    i0 = (view instanceof api.I2.HomeViewModel$f$b$a$e ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 20:
                    iA1 = ((api.I2.HomeViewModel$f$b$a) view).a();
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionEnabled;
                    block = 23; continue;
                case 22:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionDisabled;
                case 23:
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 24:
                    i0 = (view instanceof api.I2.HomeViewModel$f$b$a$d ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 25:
                    iA1 = ((api.I2.HomeViewModel$f$b$a) view).a();
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallEnabled;
                    block = 28; continue;
                case 27:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallDisabled;
                case 28:
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 29:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 30:
                    o1 = api.I2.HomeViewModel$f$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 36; continue; }
                case 31:
                    view = ((api.J5.StateBox) protectionConfigurationHolder).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
                    if (view == o0) { block = 35; continue; }
                case 32:
                    view = ((api.J5.StateBox) protectionConfigurationHolder).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
                    if (view == o0) { block = 35; continue; }
                case 33:
                    view = ((api.J5.StateBox) protectionConfigurationHolder).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                    if (view == o0) { block = 35; continue; }
                case 34:
                    view = ((api.J5.StateBox) protectionConfigurationHolder).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
                    if (view != o0) { block = 60; continue; }
                case 35:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Restarting;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 36:
                    o1 = api.I2.HomeViewModel$f$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 61; continue; }
                case 37:
                    o0 = ((api.I2.HomeViewModel$m) view).c();
                    o0 = ((api.T0.StateInfo) o0).f();
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$i$a.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 59; continue; }
                case 38:
                    i1 = 2;
                    if (i0 == i1) { block = 46; continue; }
                case 39:
                    i1 = 3;
                    if (i0 == i1) { block = 45; continue; }
                case 40:
                    view = ((api.I2.HomeViewModel$m) view).d();
                    i0 = (view instanceof api.I2.HomeViewModel$o$a ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 42:
                    iA1 = (view instanceof api.I2.HomeViewModel$o$b ? 1 : 0);
                    if (iA1 == 0) { block = 44; continue; }
                case 43:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 44:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 45:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 46:
                    view = ((api.I2.HomeViewModel$m) view).c();
                    view = ((api.T0.StateInfo) view).e();
                    i0 = (view instanceof api.T0.StateInfo$c$e ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
                    ((api.J5.StateBox) protectionConfigurationHolder).c(view);
                    block = 60; continue;
                case 48:
                    i0 = (view instanceof api.T0.StateInfo$c$c ? 1 : 0);
                    if (i0 == 0) { block = 50; continue; }
                case 49:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToThirdPartyVpn;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 50:
                    i0 = (view instanceof api.T0.StateInfo$c$d ? 1 : 0);
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToSamsungPay;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 52:
                    i0 = (view instanceof api.T0.StateInfo$c$b ? 1 : 0);
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 54:
                    i0 = (view instanceof api.T0.StateInfo$c$a ? 1 : 0);
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 56:
                    if (view != null) { block = 58; continue; }
                case 57:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                    block = 60; continue;
                case 58:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 59:
                    view = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
                    ((api.J5.StateBox) protectionConfigurationHolder).a(view);
                case 60:
                    return;
                case 61:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 62:
                    return;
            }
        }
    }

    /** s(Z)V */
    public static void setCollectiveWorkWithAdGuardVpn(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).collectiveWorkWithAdGuardVpn = arg1;
        return;
    }

    /** t(Landroid/view/View;LC5/a;)LJ5/a; */
    public static Object t(Object self, Object view, Object holder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.J5.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.StateBoxBuilder) o0).$init(o1);
        o1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Initial;
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$i$m.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$m) o2).$init(self);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$o.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$o) o3).$init(self, o4);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$p.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$p) o3).$init(self);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$q.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) o3).$init(self, holder, o4);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$r.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) o3).$init(holder, view, self, o4);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$s.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$s) o3).$init(self);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$t.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) o3).$init(holder, self, view, o4);
        view = ((api.J5.StateBoxBuilder) o0).a(o2, o3);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToSamsungPay;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$u.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$u) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToThirdPartyVpn;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$v.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$v) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.Restarting;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$c.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$c) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$d.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$d) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$e.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$e) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$f.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$f) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$g.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$g) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$h.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$h) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$i.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$i) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$j.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$j) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$k.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$k) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$l.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$l) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        holder = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$n.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$n) o0).$init(self);
        view = ((api.J5.StateBoxBuilder) view).a(holder, o0);
        view = ((api.J5.StateBoxBuilder) view).c(o1);
        return view;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).stateBox;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J5.StateBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.HomeFragment$l.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                    if (o0 == o1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    o0 = ((api.I2.HomeViewModel) o0).getProtectionConfigurationLiveData();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.Holder.class);
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.HomeViewModel$m.class);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.I2.HomeViewModel$m) o0).b();
                    i1 = 1;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).protectionConfiguration;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).easterEggPhrases;
                    o2 = api.x7.Random$c.e;
                    o1 = api.f7.q.J0(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.widget.TextView) o0).setText(i1);
                    return;
            }
        }
    }

    /** v(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V */
    public static void v(Object self, Object selectedDuration, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = api.com.adguard.android.ui.fragment.HomeFragment$i$w.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) o5).$init(selectedDuration, o0);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o2 = "Pause duration dialog";
                    i3 = 0;
                    o3 = null;
                    o4 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o1, o2, o3, o4, o5, i6, o7);
                    return;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).pauseCountdownTicker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.F2.PauseCountdownTicker) o0).f();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).pauseCountdownTicker = o0;
                    return;
            }
        }
    }

    /** x(Landroid/widget/TextView;Z)V */
    public static void x(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    oA2 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o0);
                    i1 = api.e.b.E;
                    arg2 = api.y3.ColorExtensions.a(oA2, i1);
                    i1 = 0;
                    o1 = null;
                    oA2 = api.y3.ColorExtensions.c(arg2, i1);
                    o1 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    i0 = api.e.l.vb;
                    o2 = "showPromoActivity";
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) o2};
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg2 = 0;
                    oA2 = null;
                    block = 4; continue;
                case 3:
                    i3 = 2;
                    oA2 = api.java.util.Arrays.copyOf(oA2, i3);
                    oA2 = ((api.android.content.Context) o1).getString(i0, oA2);
                    i0 = 63;
                    oA2 = api.androidx.core.text.HtmlCompat.fromHtml(oA2, i0);
                case 4:
                    ((api.android.widget.TextView) arg1).setText(oA2);
                    oA2 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$x.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$x) o0).$init(o1, arg1);
                    o0 = api.e7.Tuples$t.a(o2, o0);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    ((api.j5.CustomizableLinkMovementMethod) oA2).$init(arg1, o0);
                    ((api.android.widget.TextView) arg1).setMovementMethod(oA2);
                    block = 6; continue;
                case 5:
                    arg2 = api.e.l.sc;
                    ((api.android.widget.TextView) arg1).setText(arg2);
                case 6:
                    return;
            }
        }
    }
}
