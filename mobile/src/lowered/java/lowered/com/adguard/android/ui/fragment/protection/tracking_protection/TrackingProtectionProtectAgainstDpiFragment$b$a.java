package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) */
public final class TrackingProtectionProtectAgainstDpiFragment$b$a {
    public int e;
    public String i;
    public String j;
    public boolean k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    /** LX4/a; */
    public Object m;
    /** Lkotlin/jvm/functions/Function1; */
    public Object n;

    /** <init>(ILjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;LX4/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).n = arg7;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a.c(arg1, arg2);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$onClick";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA1 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).j;
        i1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).k;
        o2 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).l;
        o3 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).m;
        o4 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).n;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleTitle(iA1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleSummary(arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleNote(o0);
        iA1 = api.e.b.t;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleNoteColorByAttr(iA1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).u(i1, o2);
        arg1 = api.k2.d.$allocate();
        ((api.k2.d) arg1).$init(o4);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg1);
        api.X4.ViewColorStrategyExtensions.h(arg2, o3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
