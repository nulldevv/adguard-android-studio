package lowered.Q1;

/** AssistantAppTabFragment.kt (Q1.h$a$a) */
public final class AssistantAppTabFragment$a$a {
    /** LQ1/h; */
    public Object e;
    /** LI2/m$a; */
    public Object i;

    /** <init>(LQ1/h;LI2/m$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.Q1.AssistantAppTabFragment$a$a) self).e = arg1;
        ((api.Q1.AssistantAppTabFragment$a$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LQ1/h;LI2/m$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.Q1.AssistantAppTabFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(LQ1/h;LI2/m$a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$app";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg3 = api.Q1.AssistantAppTabFragment.z(arg1);
                    ((api.I2.AssistantViewModel) arg3).setSelectedApp(arg2);
                    iA1 = api.e.f.B;
                    arg3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg3).$init();
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getArguments();
                    o1 = "navigate strategy";
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.os.Bundle) arg3).putSerializable(o1, o0);
                    o0 = api.e7.Unit.a;
                    api.Q1.AssistantAppTabFragment.A(arg1, iA1, arg3);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).e;
                    arg1 = api.Q1.AssistantAppTabFragment.y(arg1);
                    arg3 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    arg3 = ((api.I2.AssistantViewModel$a) arg3).c();
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E5.Icon) arg1).a();
                    block = 3; continue;
                case 2:
                    arg1 = arg3;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    o2 = ((api.Q1.AssistantAppTabFragment$a$a) self).e;
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).b();
                    i3 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 22; continue;
                case 7:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    block = 22; continue;
                case 9:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 22; continue;
                case 11:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 22; continue;
                case 13:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    block = 22; continue;
                case 17:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i3 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (i3 == 0) { block = 24; continue; }
                case 22:
                    iA1 = api.e.l.Y2;
                case 23:
                    i3 = iA1;
                    block = 26; continue;
                case 24:
                    if (arg1 != null) { block = 30; continue; }
                case 25:
                    iA1 = api.e.l.Z2;
                    block = 23; continue;
                case 26:
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).e;
                    o4 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    l4 = ((api.I2.AssistantViewModel$a) o4).d();
                    arg1 = ((api.Q1.AssistantFragment) arg1).x(l4);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).b();
                    if (arg1 == null) { block = 28; continue; }
                case 27:
                    iA1 = api.e.b.G;
                    block = 29; continue;
                case 28:
                    iA1 = api.e.b.t;
                case 29:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummaryColorByAttr(iA1);
                    iA1 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.Q1.AssistantAppTabFragment$a$a) self).e;
                    arg3 = ((api.Q1.AssistantAppTabFragment$a$a) self).i;
                    o0 = api.Q1.g.$allocate();
                    ((api.Q1.g) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
                case 30:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.Q1.AssistantAppTabFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
