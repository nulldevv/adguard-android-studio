package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) */
public final class DnsFiltersFragment$u$a$b$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    public String j;
    /** LD4/j; */
    public Object k;
    /** Ly4/p; */
    public Object l;
    public int m;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object n;
    /** Lkotlin/jvm/internal/G; */
    public Object o;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Ljava/lang/String;LD4/j;Ly4/p;ILcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).o = arg8;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a.b(arg1);
        return;
    }

    /** b(Lkotlin/jvm/internal/G;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = api.e.l.Ut;
                    i1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(i0, i1);
                case 2:
                    return;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).j;
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o1;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).k;
                    ((api.D4.DialogProgressAnimation$j) o0).stop();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).l;
                    i1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).m;
                    ((api.y4.SceneDialog$p) o0).e(i1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).n;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a) self).o;
                    o2 = api.h2.z.$allocate();
                    ((api.h2.z) o2).$init(o1);
                    ((api.android.view.View) o0).post(o2);
                case 4:
                    return;
            }
        }
    }
}
