package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) */
public final class AllowListFragment$a$a {
    public int e;
    /** Lkotlin/jvm/functions/Function2; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;
    /** LX4/a; */
    public Object l;

    /** <init>(ILkotlin/jvm/functions/Function2;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function2;LX4/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).l = arg5;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function2;LX4/a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function2;LX4/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        arg7 = "$showAddExclusionDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg7);
        arg7 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg7);
        arg7 = "$assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg7);
        arg7 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg7);
        arg7 = "$setExclusionState";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg7);
        arg7 = "$colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, arg7);
        arg7 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a$a) arg7).$init(arg3, arg4, arg5, arg6);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg7);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).j;
        o5 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).k;
        o6 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).l;
        arg1 = api.e2.f.$allocate();
        o0 = arg1;
        o2 = arg2;
        o3 = arg3;
        ((api.e2.f) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg1);
        iA1 = api.e.e.b2;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        iA1 = api.e.b.I;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitleColorByAttr(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
