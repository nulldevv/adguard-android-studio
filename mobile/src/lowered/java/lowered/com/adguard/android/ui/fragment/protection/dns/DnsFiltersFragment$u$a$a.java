package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) */
public final class DnsFiltersFragment$u$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$textSetter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA3 = (arg3 instanceof api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    block = 3; continue;
                case 2:
                    arg3 = o0;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    iA3 = api.e.l.Wt;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setLabelText(iA3);
                    iA3 = api.e.l.Tt;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg3).setHint(iA3);
                    arg4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a$a) arg4).$init(arg3);
                    ((api.kotlin.jvm.internal.Ref$G) arg2).e = arg4;
                    o0 = arg3;
                case 5:
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) self).i;
        o2 = api.h2.x.$allocate();
        ((api.h2.x) o2).$init(o0, o1);
        ((api.E4.ActViewConfiguration$e) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
