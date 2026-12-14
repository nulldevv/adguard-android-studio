package lowered.com.adguard.android.ui.fragment.statistics;

/** com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a */
public final class RecentActivityFragment$k$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        arg1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.L(arg1);
        ((api.V2.l) arg1).M();
        ((api.y4.d) arg2).dismiss();
        return;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "$this$negative";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.D4.e) arg1).d();
        i1 = api.e.l.Bv;
        ((api.i5.d) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a) self).e;
        o1 = api.l2.c0.$allocate();
        ((api.l2.c0) o1).$init(o0);
        ((api.D4.e) arg1).e(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.e.class);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
