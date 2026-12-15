package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) */
public final class DnsFiltersFragment$u$a$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    public int l;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;ILy4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;ILy4/p;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i3 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = arg1;
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    o7 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$filterInfo";
                    o1 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$getFilterInfo";
                    o2 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "dialog";
                    o5 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
                    o0 = "progress";
                    o4 = arg7;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o8).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 17; continue; }
                case 2:
                    i3 = api.N8.o.y(o0);
                    i6 = 1;
                    i3 = i3 ^ i6;
                    if (i3 != 0) { block = 5; continue; }
                case 3:
                    o9 = ((api.kotlin.jvm.internal.Ref$G) o8).e;
                    o9 = bridge.Runtime.cast(o9, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o9 == null) { block = 5; continue; }
                case 4:
                    i10 = api.e.l.Vt;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o9).y(i10, i6);
                case 5:
                    i9 = 0;
                    o9 = null;
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o9;
                case 8:
                    if (o0 == null) { block = 17; continue; }
                case 9:
                    i3 = api.android.webkit.URLUtil.isValidUrl(o0);
                    if (i3 != 0) { block = 12; continue; }
                case 10:
                    o10 = ((api.kotlin.jvm.internal.Ref$G) o8).e;
                    o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o10 == null) { block = 12; continue; }
                case 11:
                    i11 = api.e.l.Ut;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o10).y(i11, i6);
                case 12:
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = o0;
                    block = 15; continue;
                case 14:
                    o3 = o9;
                case 15:
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    ((api.D4.DialogProgressAnimation$j) arg7).start();
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.A(arg2);
                    o9 = ((api.m3.Threading) o0).getBackground();
                    o10 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a.$allocate();
                    o0 = o10;
                    o1 = arg3;
                    o2 = arg4;
                    o4 = arg7;
                    o5 = arg6;
                    i6 = arg5;
                    o7 = arg2;
                    o8 = arg1;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8);
                    ((api.m3.WorkExecutor$P) o9).d(o10);
                case 17:
                    return;
            }
        }
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i7 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.St;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).k;
        i7 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).l;
        o0 = api.h2.y.$allocate();
        o2 = o0;
        ((api.h2.y) o2).$init(o3, o4, o5, o6, i7);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
