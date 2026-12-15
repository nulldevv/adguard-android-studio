package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) */
public final class AdBlockingFragment$c$a {
    /** LX4/a; */
    public Object e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment; */
    public Object j;

    /** <init>(LX4/a;ZLcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.d;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment) arg1).K();
        o0 = api.x3.BundleExtensions.i(o0, o1);
        api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.E(arg1, iA1, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).e;
        iA3 = api.e.e.z1;
        i0 = api.e.e.A1;
        api.X4.ViewColorStrategyExtensions.i(arg2, arg1, iA3, i0);
        iA1 = api.e.l.v0;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleTitle(iA1);
        iA1 = api.e.l.r0;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleSummary(iA1);
        iA1 = api.e.l.v0;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setSwitchTalkback(iA1);
        iA1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).i;
        arg3 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a$a.$allocate();
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).j;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a$a) arg3).$init(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).u(iA1, arg3);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).e;
        api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).j;
        arg3 = api.e2.b.$allocate();
        ((api.e2.b) arg3).$init(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
