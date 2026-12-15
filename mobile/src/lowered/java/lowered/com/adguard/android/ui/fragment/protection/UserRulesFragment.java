package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment) */
public final class UserRulesFragment {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b; */
    public static Object t;
    /** LC3/a; */
    public static Object u;
    /** Le7/g; */
    public Object threading;
    /** Le7/g; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroid/widget/ImageView; */
    public Object headerIcon;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment.t = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment.u = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$M.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$M) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$N) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$O.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$O) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$P) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.X2.UserRulesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$Q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$R.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$R) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).n = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment.y0(arg1, arg2);
        return;
    }

    /** C(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V */
    public static void C(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment.w0(arg1, arg2, arg3, arg4);
        return;
    }

    /** C0(Landroid/view/View;LC5/b;)V */
    public static void C0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C5.OptionalHolder) arg2).a();
                    o0 = bridge.Runtime.cast(o0, api.X2.UserRulesViewModel$d.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (o0 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.f7.q.m();
                    block = 6; continue;
                case 4:
                    i0 = (o0 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).n0(arg1, arg2);
                case 6:
                    o0 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o0).$init(arg1, arg2);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).transitiveWarningHandler = o0;
                    ((api.A2.TransitiveWarningHandler) o0).c();
                    return;
                case 7:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V */
    public static void D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).j0(arg2, arg3, arg4);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I */
    public static int E(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).l0(arg2);
        return iA0;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Landroid/widget/ImageView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).headerIcon;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I */
    public static int G(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).p0(arg2);
        return iA0;
    }

    /** H()LC3/a; */
    public static Object H() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.u;
        return o0;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LN4/Q; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).searchView;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I */
    public static int K(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).q0(arg2);
        return iA0;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lm3/N; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).getThreading();
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I */
    public static int M(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).s0(arg2);
        return iA0;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).getVm();
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;ILandroid/os/Bundle;)V */
    public static void O(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;[IILandroid/os/Bundle;)V */
    public static void P(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).headerIcon = arg2;
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/Q;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/c0;LX2/c$d;)V */
    public static void S(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).u0(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LC4/e;Landroid/app/Activity;I)V */
    public static void T(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).v0(arg2, arg3, arg4);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;LX2/c$d;)V */
    public static void U(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).x0(arg2, arg3);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object V(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).z0(arg2, arg3);
        return arg1;
    }

    /** W(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/d0;LX2/c$d;)V */
    public static void W(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).A0(arg2, arg3);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).B0(arg2, arg3);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)V */
    public static void Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).C0(arg2, arg3);
        return;
    }

    /** Z(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void Z(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).D0(arg2, arg3, arg4);
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).E0(arg2, arg3);
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V */
    public static void b0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).F0(arg2, arg3);
        return;
    }

    /** c0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void c0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).G0(arg2, arg3, arg4);
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).H0(arg2, arg3);
        return;
    }

    /** e0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).K0(arg2);
        return;
    }

    /** f0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V */
    public static void f0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).L0();
        return;
    }

    /** g0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;I)V */
    public static void g0(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).M0(arg2);
        return;
    }

    /** h0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V */
    public static void h0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).O0(arg2);
        return;
    }

    /** i0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V */
    public static void i0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg1).P0();
        return;
    }

    /** r0()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** w0(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V */
    public static void w0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA3 = (arg3 instanceof api.android.widget.TextView ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg4 = arg3;
                    arg4 = bridge.Runtime.cast(arg4, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg4 = null;
                case 3:
                    if (arg4 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$z) o1).$init(arg1, arg2);
                    arg1 = "showSupportScreen";
                    arg1 = api.e7.Tuples$t.a(arg1, o1);
                    arg1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) arg1};
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(arg3, arg1);
                    ((api.android.widget.TextView) arg4).setMovementMethod(o0);
                case 6:
                    return;
            }
        }
    }

    /** y0(LL4/b;Landroid/view/View;)V */
    public static void y0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** z0(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$B) o1).$init(arg2, arg1, self);
        iA1 = 2;
        iA2 = 0;
        arg2 = null;
        arg1 = api.N4.LinearRecyclerPackager$K.d(o0, arg2, o1, iA1, arg2);
        return arg1;
    }

    /** A0(LN4/d0;LX2/c$d;)V */
    public static void A0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
        ((api.kotlin.jvm.internal.Ref$E) o0).$init();
        i1 = -1;
        ((api.kotlin.jvm.internal.Ref$E) o0).e = i1;
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$C.e;
        ((api.N4.SwipeHandlers$a0) arg1).i(o1);
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$D) o1).$init(o0, arg2, self);
        ((api.N4.SwipeHandlers$a0) arg1).a(o1);
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) o1).$init(arg2, self, o0);
        ((api.N4.SwipeHandlers$a0) arg1).j(o1);
        arg1 = ((api.N4.SwipeHandlers$a0) arg1).f();
        iA2 = api.e.l.uF;
        ((api.i5.TextLambdaHolder) arg1).h(iA2);
        return;
    }

    /** B0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V */
    public static void B0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.X2.UserRulesViewModel$d) arg2).getColorStrategy();
                    i0 = api.e.e.l1;
                    i1 = api.e.e.m1;
                    api.X4.ViewColorStrategyExtensions.i(arg1, arg2, i0, i1);
                case 2:
                    return;
            }
        }
    }

    /** D0(LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void D0(Object self, Object configuration, Object sourceView, Object addRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        i4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).k0(configuration);
        i5 = api.e.l.M0;
        o6 = ((api.X2.UserRulesViewModel$d) configuration).getRedirectToKbLink();
        i1 = 0;
        o1 = null;
        o3 = "Add rule";
        o0 = self;
        o2 = addRule;
        o7 = sourceView;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) o0).N0(o1, o2, o3, i4, i5, o6, o7);
        return;
    }

    /** E0(LX2/c$d;Landroid/view/View;)V */
    public static void E0(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$F) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Clear UserRules dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** F0(LX2/c$d;Landroid/view/View;)V */
    public static void F0(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$G) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable UserRules dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** G0(LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void G0(Object self, Object configuration, Object arg2, Object editRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, i7 = 0;
        i4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).o0(configuration);
        i5 = api.e.l.N0;
        o6 = ((api.X2.UserRulesViewModel$d) configuration).getRedirectToKbLink();
        i7 = 0;
        o7 = null;
        o3 = "Edit rule";
        o0 = self;
        o1 = arg2;
        o2 = editRule;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) o0).N0(o1, o2, o3, i4, i5, o6, o7);
        return;
    }

    /** H0(LX2/c$d;Landroid/view/View;)V */
    public static void H0(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$H) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Enable UserRules dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** I0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V */
    public static void I0(Object self, Object activity, Object uri, Object userRuleType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I) o4).$init(self, userRuleType, uri, activity);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Export dialogs";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = activity;
        api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** J0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V */
    public static void J0(Object self, Object activity, Object uri, Object userRuleType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J) o4).$init(self, userRuleType, uri, activity);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Import dialogs";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = activity;
        api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** K0(Landroid/view/View;)V */
    public static void K0(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.a5.Snack$h.$allocate();
        ((api.a5.Snack$h) o0).$init(view);
        iA1 = api.e.l.sF;
        view = ((api.a5.AbstractSnackBuilder) o0).r(iA1);
        view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
        i0 = -1;
        view = ((api.a5.AbstractSnackBuilder) view).k(i0);
        view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
        ((api.a5.AbstractSnackBuilder) view).y();
        return;
    }

    /** L0()V */
    public static void L0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.tF;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = -1;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    return;
            }
        }
    }

    /** M0(I)V */
    public static void M0(Object self, int dialogMessage) throws Throwable {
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
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K) o4).$init(dialogMessage, o0, o1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Storage permission denined forever";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** N0(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V */
    public static void N0(Object self, Object rule, Object lambda, Object name, int titleId, int buttonId, Object redirectToKbLink, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L.$allocate();
                    o1 = o8;
                    i2 = titleId;
                    o3 = redirectToKbLink;
                    o4 = rule;
                    o5 = self;
                    o6 = lambda;
                    i7 = buttonId;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) o1).$init(i2, o3, o4, o5, o6, i7);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = name;
                    o3 = sourceView;
                    o4 = o8;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** O0(LX2/a;)V */
    public static void O0(Object self, Object userRuleType) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.g5.FileManagerWrapper.a;
        o3 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$S.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$S) o3).$init(self, userRuleType);
        i5 = 8;
        i6 = 0;
        o6 = null;
        i2 = 1001;
        i4 = 0;
        o4 = null;
        o1 = self;
        api.g5.FileManagerWrapper.k(o0, o1, i2, o3, o4, i5, o6);
        return;
    }

    /** P0()V */
    public static void P0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.g5.FileManagerWrapper.a;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 1000;
        i3 = 0;
        o3 = null;
        o1 = self;
        api.g5.FileManagerWrapper.i(o0, o1, i2, o3, i4, o5);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).m0();
        return o0;
    }

    /** j0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V */
    public static void j0(Object self, Object input, Object dialog, Object addOrEditResult) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (input == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    addOrEditResult = ((api.kotlin.jvm.functions.Function1) addOrEditResult).invoke(o0);
                    addOrEditResult = bridge.Runtime.cast(addOrEditResult, api.X2.UserRulesViewModel$c.class);
                    i0 = (addOrEditResult instanceof api.X2.UserRulesViewModel$c$b ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.y4.DialogInterface) dialog).dismiss();
                    block = 13; continue;
                case 5:
                    iA2 = (addOrEditResult instanceof api.X2.UserRulesViewModel$c$a ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 6:
                    addOrEditResult = bridge.Runtime.cast(addOrEditResult, api.X2.UserRulesViewModel$c$a.class);
                    dialog = ((api.X2.UserRulesViewModel$c$a) addOrEditResult).a();
                    addOrEditResult = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$e.a;
                    iA2 = ((api.java.lang.Enum) dialog).ordinal();
                    iA2 = ((int[]) addOrEditResult)[iA2];
                    iA3 = 1;
                    if (iA2 == iA3) { block = 12; continue; }
                case 7:
                    i0 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 8:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    iA2 = api.e.l.R0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, iA3);
                    block = 13; continue;
                case 11:
                    iA2 = api.e.l.P0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, iA3);
                    block = 13; continue;
                case 12:
                    iA2 = api.e.l.O0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).y(iA2, iA3);
                case 13:
                    return;
            }
        }
    }

    /** k0(LX2/c$d;)I */
    public static int k0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.S0;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.y0;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** l0(LX2/c$d;)I */
    public static int l0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.UE;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.z5;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0()Lz/e; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.UserRulesScreen;
        return o0;
    }

    /** n0(Landroid/view/View;LC5/b;)Ljava/util/List; */
    public static Object n0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o6 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$q) o6).$init(o0);
                    o15 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$r.$allocate();
                    o14 = arg1;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$r) o15).$init(o14);
                    o13 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) o13).$init(o0, o1);
                    o12 = api.A2.TransitiveWarningBundle.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    o11 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o11);
                    i3 = api.e.l.yF;
                    i10 = 0;
                    o10 = null;
                    o4 = new api.java.lang.Object[i10];
                    i9 = 63;
                    i29 = 0;
                    o29 = null;
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o17 = o29;
                    block = 3; continue;
                case 2:
                    o4 = api.java.util.Arrays.copyOf(o4, i10);
                    o2 = ((api.android.content.Context) o2).getString(i3, o4);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i9);
                    o17 = o2;
                case 3:
                    o2 = ((api.android.view.View) arg1).getContext();
                    i3 = api.e.l.xF;
                    o18 = ((api.android.content.Context) o2).getText(i3);
                    o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$g) o2).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$h) o3).$init(o0);
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$i) o4).$init(o1);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o12;
                    o19 = o2;
                    o20 = o3;
                    o21 = o4;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o8 = api.A2.TransitiveWarningBundle.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o11);
                    i3 = api.e.l.zF;
                    o4 = new api.java.lang.Object[i10];
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o31 = o29;
                    block = 6; continue;
                case 5:
                    o4 = api.java.util.Arrays.copyOf(o4, i10);
                    o2 = ((api.android.content.Context) o2).getString(i3, o4);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i9);
                    o31 = o2;
                case 6:
                    o2 = ((api.android.view.View) arg1).getContext();
                    i3 = api.e.l.xF;
                    o32 = ((api.android.content.Context) o2).getText(i3);
                    o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$j) o2).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$k) o3).$init(o0);
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$l) o4).$init(o1);
                    i41 = 992;
                    i42 = 0;
                    o42 = null;
                    i36 = 0;
                    o36 = null;
                    i37 = 0;
                    o37 = null;
                    i38 = 0;
                    o38 = null;
                    i39 = 0;
                    o39 = null;
                    i40 = 0;
                    o40 = null;
                    o30 = o8;
                    o33 = o2;
                    o34 = o3;
                    o35 = o4;
                    ((api.A2.TransitiveWarningBundle) o30).$init(o31, o32, o33, o34, o35, o36, o37, i38, i39, i40, i41, o42);
                    o7 = api.A2.TransitiveWarningBundle.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o11);
                    i3 = api.e.l.E5;
                    o4 = new api.java.lang.Object[i10];
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    o3 = o29;
                    block = 9; continue;
                case 8:
                    o4 = api.java.util.Arrays.copyOf(o4, i10);
                    o2 = ((api.android.content.Context) o2).getString(i3, o4);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i9);
                    o3 = o2;
                case 9:
                    o2 = ((api.android.view.View) arg1).getContext();
                    i4 = api.e.l.C5;
                    o4 = ((api.android.content.Context) o2).getText(i4);
                    o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$m) o5).$init(o1);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    o2 = o7;
                    o23 = o5;
                    o5 = o6;
                    o43 = o7;
                    o7 = o23;
                    o44 = o8;
                    o8 = o18;
                    o9 = o19;
                    i10 = i20;
                    o45 = o11;
                    i11 = i21;
                    o46 = o12;
                    i12 = i22;
                    o20 = o13;
                    i13 = i16;
                    o14 = o17;
                    ((api.A2.TransitiveWarningBundle) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, i11, i12, i13, o14);
                    o2 = api.A2.TransitiveWarningBundle.$allocate();
                    o3 = ((api.android.view.View) arg1).getContext();
                    o4 = o45;
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    i5 = api.e.l.F5;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i5 != 0) { block = 11; continue; }
                case 10:
                    o8 = o29;
                    i5 = 63;
                    block = 12; continue;
                case 11:
                    o7 = api.java.util.Arrays.copyOf(o7, i6);
                    o3 = ((api.android.content.Context) o3).getString(i5, o7);
                    i5 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i5);
                    o8 = o3;
                case 12:
                    o3 = ((api.android.view.View) arg1).getContext();
                    i7 = api.e.l.D5;
                    o9 = ((api.android.content.Context) o3).getText(i7);
                    o12 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$n) o12).$init(o1);
                    i18 = 992;
                    i19 = 0;
                    o19 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i3 = 0;
                    o3 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o7 = o2;
                    o10 = o15;
                    o11 = o15;
                    i15 = i3;
                    ((api.A2.TransitiveWarningBundle) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, i16, i17, i18, o19);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o4);
                    i4 = api.e.l.dv;
                    o8 = new api.java.lang.Object[i6];
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    o17 = o29;
                    block = 15; continue;
                case 14:
                    o6 = api.java.util.Arrays.copyOf(o8, i6);
                    o4 = ((api.android.content.Context) o7).getString(i4, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    o17 = o4;
                case 15:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.av;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$o) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$f) o5).$init(o1);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o3;
                    o19 = o4;
                    o21 = o5;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o5 = o43;
                    o4 = o44;
                    o1 = o46;
                    o1 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o1, (api.A2.TransitiveWarningBundle) o4, (api.A2.TransitiveWarningBundle) o5, (api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o3};
                    o1 = api.f7.q.p(o1);
                    return o1;
            }
        }
    }

    /** o0(LX2/c$d;)I */
    public static int o0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.T0;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.z0;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    if (data == null) { block = 19; continue; }
                case 1:
                    data = ((api.android.content.Intent) data).getData();
                    if (data != null) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = "user_filter_mode";
                    o1 = ((api.android.os.Bundle) o1).getSerializable(o3);
                    block = 8; continue;
                case 7:
                    o1 = o2;
                case 8:
                    i3 = (o1 instanceof api.X2.UserFilterType ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X2.UserFilterType.class);
                case 10:
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    i1 = -1;
                    if (resultCode == i1) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    resultCode = 1000;
                    if (requestCode == resultCode) { block = 18; continue; }
                case 15:
                    resultCode = 1001;
                    if (requestCode == resultCode) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).I0(o0, data, o2);
                    block = 19; continue;
                case 18:
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).J0(o0, data, o2);
                case 19:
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
        iA3 = api.e.g.q2;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
                    permissions = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.g(grantResults, permissions);
                    permissions = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (permissions != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o3 = "user_filter_mode";
                    o1 = ((api.android.os.Bundle) o1).getSerializable(o3);
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    i3 = (o1 instanceof api.X2.UserFilterType ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X2.UserFilterType.class);
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i1 = 1;
                    if (requestCode == i1) { block = 15; continue; }
                case 12:
                    i1 = 2;
                    if (requestCode == i1) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    oA1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$s) oA1).$init(self, o0);
                    o0 = "android.permission.READ_EXTERNAL_STORAGE";
                    api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.b(permissions, o0, grantResults, oA1);
                    block = 16; continue;
                case 15:
                    oA1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$t) oA1).$init(self, o2, o0);
                    o0 = "android.permission.WRITE_EXTERNAL_STORAGE";
                    api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.b(permissions, o0, grantResults, oA1);
                case 16:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "user_filter_mode";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.X2.UserFilterType ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.X2.UserFilterType.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    i2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, o1, i2, o1);
                    return;
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).getVm();
                    ((api.X2.UserRulesViewModel) o1).O(o0);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).softInputModeAssistant;
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
        iA2 = api.e.f.z8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).searchView = savedInstanceState;
        iA2 = api.e.f.k2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o3 = savedInstanceState;
        o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView.class);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).getVm();
        savedInstanceState = ((api.X2.UserRulesViewModel) savedInstanceState).getConfigurationLiveData();
        o6 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
        o7 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u.$allocate();
        o0 = o7;
        o1 = self;
        o2 = view;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$u) o0).$init(o1, o2, o3, o4, o5);
        view = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$v) view).$init(o7);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o6, view);
        view = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }

    /** p0(LX2/c$d;)I */
    public static int p0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.g.H3;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.g.i3;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** q0(LX2/c$d;)I */
    public static int q0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.vF;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.A5;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** s0(LX2/c$d;)I */
    public static int s0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.wF;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.B5;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t0()LX2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.X2.UserRulesViewModel.class);
        return o0;
    }

    /** u0(LN4/c0;LX2/c$d;)V */
    public static void u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) o0).$init(self, arg2);
        ((api.N4.SwipeHandlers$a0) arg1).a(o0);
        arg2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$x.e;
        ((api.N4.SwipeHandlers$a0) arg1).i(arg2);
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) self).searchView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 4:
                    return i0;
            }
        }
    }

    /** v0(LC4/e;Landroid/app/Activity;I)V */
    public static void v0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        o0 = ((api.C4.MessageViewPackager$e) arg1).d();
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$y) o1).$init(arg3);
        ((api.i5.TextLambdaHolder) o0).j(o1);
        arg3 = 1;
        ((api.C4.MessageViewPackager$e) arg1).h(arg3);
        oA3 = api.d2.v.$allocate();
        ((api.d2.v) oA3).$init(arg2, self);
        ((api.C4.MessageViewPackager$e) arg1).f(oA3);
        return;
    }

    /** x0(Landroid/widget/ImageView;LX2/c$d;)V */
    public static void x0(Object self, Object option, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.x;
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$A) o1).$init(configuration, self, option);
        configuration = api.L4.PopupPackager$f.a(option, i0, o1);
        o0 = api.d2.w.$allocate();
        ((api.d2.w) o0).$init(configuration);
        ((api.android.view.View) option).setOnClickListener(o0);
        return;
    }
}
