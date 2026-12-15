package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) */
public final class DnsFiltersFragment$u$b$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Lt7/a; */
    public Object l;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lt7/a;Ly4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lt7/a;Ly4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$filterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$addCustomFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$showErrorSnack";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    arg7 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg7 = bridge.Runtime.cast(arg7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg7 == null) { block = 11; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a$a) o0).$init(arg1, arg3);
                    arg3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg7).u(o0);
                    if (arg3 == null) { block = 11; continue; }
                case 2:
                    iA6 = api.N8.o.y(arg3);
                    if (iA6 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA2 = api.e.l.Vt;
                    iA6 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(iA2, iA6);
                case 5:
                    iA2 = 0;
                    arg3 = null;
                case 6:
                    if (arg3 == null) { block = 11; continue; }
                case 7:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg2).e;
                    arg1 = bridge.Runtime.cast(arg1, api.y.DnsFilterInfo.class);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    ((api.y.DnsFilterInfo) arg1).setTitle(arg3);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    ((api.t7.Functions$a) arg5).invoke();
                case 10:
                    ((api.y4.DialogInterface) arg6).dismiss();
                case 11:
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.Xt;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).l;
        o0 = api.h2.C.$allocate();
        o2 = o0;
        ((api.h2.C) o2).$init(o3, o4, o5, o6, o7);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
