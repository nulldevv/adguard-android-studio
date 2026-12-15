package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) */
public final class AllowListFragment$j {
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(arg1);
        o0 = api.z.EventRefererPage.AddWebsiteToAllowListDialog;
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment) arg1).P();
        ((api.M5.TelemetryViewModel) arg2).b(o0, arg1);
        return;
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.h1;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.C4.AbstractDialogPackager) arg1).o();
        i1 = api.e.l.i1;
        ((api.C4.MessageViewPackager$f) o0).g(i1);
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        i1 = api.e.g.k;
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).i;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a) o2).$init(o0, o3, o4);
        ((api.C4.DefaultDialogPackager$b) arg1).C(i1, o2);
        o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).i;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b) o1).$init(o0, o2, o3);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).e;
        o1 = api.e2.j.$allocate();
        ((api.e2.j) o1).$init(o0);
        ((api.C4.AbstractDialogPackager) arg1).x(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
