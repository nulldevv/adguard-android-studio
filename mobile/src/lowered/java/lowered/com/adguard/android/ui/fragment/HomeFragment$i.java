package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.HomeFragment$i */
public final class HomeFragment$i {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch; */
    public Object a;
    public boolean b;
    /** LJ5/a; */
    public Object c;
    /** LF2/e; */
    public Object d;
    /** Landroid/widget/ImageView; */
    public Object e;
    /** Landroid/widget/TextView; */
    public Object f;
    /** Landroid/widget/TextView; */
    public Object g;
    /** Ljava/util/List; */
    public Object h;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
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
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j = arg1;
                    ((api.java.lang.Object) self).$init();
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.class);
                    api.kotlin.jvm.internal.p.d(o10);
                    o1 = api.l5.a.Default;
                    o2 = api.k5.g.$allocate();
                    i3 = api.e.k.d;
                    i4 = api.e.k.c;
                    ((api.k5.g) o2).$init(i3, i4);
                    o1 = api.e7.t.a(o1, o2);
                    o2 = api.l5.a.Pause;
                    o3 = api.k5.g.$allocate();
                    i4 = api.e.k.f;
                    i5 = api.e.k.e;
                    ((api.k5.g) o3).$init(i4, i5);
                    o2 = api.e7.t.a(o2, o3);
                    o1 = new api.e7.n[] {(api.e7.n) o1, (api.e7.n) o2};
                    o2 = api.f7.L.k(o1);
                    o3 = api.k5.h.$allocate();
                    o1 = ((api.android.view.View) o10).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o4);
                    i5 = api.e.b.k;
                    i1 = api.y3.c.a(o1, i5);
                    o5 = ((api.android.view.View) o10).getContext();
                    api.kotlin.jvm.internal.p.f(o5, o4);
                    i6 = api.e.b.j;
                    i5 = api.y3.c.a(o5, i6);
                    o6 = ((api.android.view.View) o10).getContext();
                    api.kotlin.jvm.internal.p.f(o6, o4);
                    i4 = api.e.b.i;
                    i4 = api.y3.c.a(o6, i4);
                    ((api.k5.h) o3).$init(i1, i5, i4);
                    o1 = api.l5.g.On;
                    o4 = ((api.android.view.View) o10).getContext();
                    i5 = api.e.l.Ub;
                    o4 = ((api.android.content.Context) o4).getString(i5);
                    o1 = api.e7.t.a(o1, o4);
                    o4 = api.l5.g.Off;
                    o5 = ((api.android.view.View) o10).getContext();
                    i6 = api.e.l.Tb;
                    o5 = ((api.android.content.Context) o5).getString(i6);
                    o4 = api.e7.t.a(o4, o5);
                    o5 = api.l5.g.Paused;
                    o6 = ((api.android.view.View) o10).getContext();
                    i7 = api.e.l.Vb;
                    o6 = ((api.android.content.Context) o6).getString(i7);
                    o5 = api.e7.t.a(o5, o6);
                    o1 = new api.e7.n[] {(api.e7.n) o1, (api.e7.n) o4, (api.e7.n) o5};
                    o4 = api.f7.L.k(o1);
                    o7 = api.l5.e$a.e;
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
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).a = o10;
                    i0 = api.e.f.p7;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    o3 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg1);
                    i3 = ((api.I2.G) o3).V();
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(o2);
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    api.W4.r.b(o2, i5, i3, o4);
                    block = 3; continue;
                case 2:
                    o3 = api.P1.A.$allocate();
                    ((api.P1.A) o3).$init(self, arg1);
                    ((api.android.view.View) o2).setOnClickListener(o3);
                case 3:
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).e = o2;
                    i0 = api.e.f.F7;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    o3 = api.P1.B.$allocate();
                    ((api.P1.B) o3).$init(self);
                    ((api.android.view.View) o2).setOnClickListener(o3);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).f = o2;
                    i0 = api.e.f.B7;
                    arg2 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o2 = api.P1.C.$allocate();
                    ((api.P1.C) o2).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).g = o0;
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
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).h = arg2;
                    arg2 = api.com.adguard.android.ui.fragment.HomeFragment$i$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$b) arg2).$init(arg1, self);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).i = arg2;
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
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).i;
        return arg1;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LF2/e; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).d;
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).e;
        return arg1;
    }

    /** g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).g;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).f;
        return arg1;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LJ5/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).c;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/HomeFragment$i;LF2/e;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).d = arg2;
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
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "this$1";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).c;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    arg1 = ((api.J5.a) arg1).b();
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
                    arg3 = api.z.d.ResumeProtectionClick;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.a) arg1).a(arg3, o0);
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.G) arg1).L0();
                    block = 8; continue;
                case 6:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.G) arg1).L0();
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    arg3 = api.z.d.PauseProtectionClick;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg2).f0();
                    ((api.M5.a) arg1).a(arg3, o0);
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment.K(arg2);
                    ((api.I2.G) arg1).k0();
                case 8:
                    return;
            }
        }
    }

    /** q(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).u();
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) arg1).u();
        return;
    }

    /** n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).a;
        return o0;
    }

    /** p(Landroid/view/View;LC5/a;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "protectionConfigurationHolder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).t(arg1, arg2);
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).c = arg1;
                case 2:
                    arg1 = ((api.C5.a) arg2).a();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.G$m.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).c;
                    if (arg2 == null) { block = 62; continue; }
                case 3:
                    o0 = ((api.I2.G$m) arg1).a();
                    i1 = (o0 instanceof api.I2.G$f$b ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 4:
                    arg1 = ((api.I2.G$m) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.G$f$b.class);
                    arg1 = ((api.I2.G$f$b) arg1).a();
                    i0 = (arg1 instanceof api.I2.G$f$b$a$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    iA1 = ((api.I2.G$f$b$a) arg1).a();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingEnabled;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingDisabled;
                case 8:
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 9:
                    i0 = (arg1 instanceof api.I2.G$f$b$a$b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    iA1 = ((api.I2.G$f$b$a) arg1).a();
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled;
                    block = 13; continue;
                case 12:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled;
                case 13:
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 14:
                    i0 = (arg1 instanceof api.I2.G$f$b$a$c ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    iA1 = ((api.I2.G$f$b$a) arg1).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionEnabled;
                    block = 18; continue;
                case 17:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionDisabled;
                case 18:
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 19:
                    i0 = (arg1 instanceof api.I2.G$f$b$a$e ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 20:
                    iA1 = ((api.I2.G$f$b$a) arg1).a();
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionEnabled;
                    block = 23; continue;
                case 22:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionDisabled;
                case 23:
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 24:
                    i0 = (arg1 instanceof api.I2.G$f$b$a$d ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 25:
                    iA1 = ((api.I2.G$f$b$a) arg1).a();
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallEnabled;
                    block = 28; continue;
                case 27:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallDisabled;
                case 28:
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 29:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 30:
                    o1 = api.I2.G$f$c.a;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 36; continue; }
                case 31:
                    arg1 = ((api.J5.a) arg2).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
                    if (arg1 == o0) { block = 35; continue; }
                case 32:
                    arg1 = ((api.J5.a) arg2).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
                    if (arg1 == o0) { block = 35; continue; }
                case 33:
                    arg1 = ((api.J5.a) arg2).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                    if (arg1 == o0) { block = 35; continue; }
                case 34:
                    arg1 = ((api.J5.a) arg2).b();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
                    if (arg1 != o0) { block = 60; continue; }
                case 35:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Restarting;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 36:
                    o1 = api.I2.G$f$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 61; continue; }
                case 37:
                    o0 = ((api.I2.G$m) arg1).c();
                    o0 = ((api.T0.i) o0).f();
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
                    arg1 = ((api.I2.G$m) arg1).d();
                    i0 = (arg1 instanceof api.I2.G$o$a ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 42:
                    iA1 = (arg1 instanceof api.I2.G$o$b ? 1 : 0);
                    if (iA1 == 0) { block = 44; continue; }
                case 43:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 44:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 45:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 46:
                    arg1 = ((api.I2.G$m) arg1).c();
                    arg1 = ((api.T0.i) arg1).e();
                    i0 = (arg1 instanceof api.T0.i$c$e ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
                    ((api.J5.a) arg2).c(arg1);
                    block = 60; continue;
                case 48:
                    i0 = (arg1 instanceof api.T0.i$c$c ? 1 : 0);
                    if (i0 == 0) { block = 50; continue; }
                case 49:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToThirdPartyVpn;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 50:
                    i0 = (arg1 instanceof api.T0.i$c$d ? 1 : 0);
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToSamsungPay;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 52:
                    i0 = (arg1 instanceof api.T0.i$c$b ? 1 : 0);
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 54:
                    i0 = (arg1 instanceof api.T0.i$c$a ? 1 : 0);
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 56:
                    if (arg1 != null) { block = 58; continue; }
                case 57:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
                    ((api.J5.a) arg2).a(arg1);
                    block = 60; continue;
                case 58:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 59:
                    arg1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
                    ((api.J5.a) arg2).a(arg1);
                case 60:
                    return;
                case 61:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 62:
                    return;
            }
        }
    }

    /** s(Z)V */
    public static void s(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).b = arg1;
        return;
    }

    /** t(Landroid/view/View;LC5/a;)LJ5/a; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.J5.b.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.b) o0).$init(o1);
        o1 = api.com.adguard.android.ui.fragment.HomeFragment$l.Initial;
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$i$m.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$m) o2).$init(self);
        o0 = ((api.J5.b) o0).a(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Disabled;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$o.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$o) o3).$init(self, o4);
        o0 = ((api.J5.b) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabling;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$p.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$p) o3).$init(self);
        o0 = ((api.J5.b) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Enabled;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$q.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$q) o3).$init(self, arg2, o4);
        o0 = ((api.J5.b) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.EnabledTrial;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$r.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$r) o3).$init(arg2, arg1, self, o4);
        o0 = ((api.J5.b) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Paused;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$s.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$s) o3).$init(self);
        o0 = ((api.J5.b) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedTimer;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$i$t.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$t) o3).$init(arg2, self, arg1, o4);
        arg1 = ((api.J5.b) o0).a(o2, o3);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToSamsungPay;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$u.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$u) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.PausedDueToThirdPartyVpn;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$v.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$v) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.Restarting;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$c.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$c) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$d.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$d) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAdBlockingDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$e.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$e) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$f.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$f) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToTrackingProtectionDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$g.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$g) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$h.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$h) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToAnnoyanceBlockingDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$i.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$i) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$j.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$j) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToDnsProtectionDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$k.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$k) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallEnabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$l.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$l) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.HomeFragment$l.RestartingDueToFirewallDisabled;
        o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$n.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$i$n) o0).$init(self);
        arg1 = ((api.J5.b) arg1).a(arg2, o0);
        arg1 = ((api.J5.b) arg1).c(o1);
        return arg1;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).c;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J5.a) o0).b();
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
                    o0 = ((api.I2.G) o0).X();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.a.class);
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.G$m.class);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.I2.G$m) o0).b();
                    i1 = 1;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).g;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).h;
                    o2 = api.x7.c.e;
                    o1 = api.f7.q.J0(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.widget.TextView) o0).setText(i1);
                    return;
            }
        }
    }

    /** v(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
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
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$w) o5).$init(arg1, o0);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o2 = "Pause duration dialog";
                    i3 = 0;
                    o3 = null;
                    o4 = arg2;
                    api.C4.l.b(o1, o2, o3, o4, o5, i6, o7);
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
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.F2.e) o0).f();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).d = o0;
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
                    api.kotlin.jvm.internal.p.f(oA2, o0);
                    i1 = api.e.b.E;
                    arg2 = api.y3.c.a(oA2, i1);
                    i1 = 0;
                    o1 = null;
                    oA2 = api.y3.c.c(arg2, i1);
                    o1 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.p.f(o1, o0);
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
                    oA2 = api.j5.b.$allocate();
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$i$x.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$i) self).j;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i$x) o0).$init(o1, arg1);
                    o0 = api.e7.t.a(o2, o0);
                    o0 = new api.e7.n[] {(api.e7.n) o0};
                    ((api.j5.b) oA2).$init(arg1, o0);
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
