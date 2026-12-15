package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) */
public final class AllowListFragment$k$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object i;
    public String j;
    public boolean k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$exclusion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$editRuleInRecycler";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a$a) o4).$init(arg5);
                    o0 = arg2;
                    o1 = arg3;
                    i3 = arg4;
                    o5 = arg6;
                    api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.E(o0, o1, o2, i3, o4, o5);
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i6 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.k1;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).j;
        i6 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).l;
        o0 = api.e2.n.$allocate();
        o2 = o0;
        ((api.e2.n) o2).$init(o3, o4, o5, i6, o7);
        ((api.D4.Buttons$e) arg1).e(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
