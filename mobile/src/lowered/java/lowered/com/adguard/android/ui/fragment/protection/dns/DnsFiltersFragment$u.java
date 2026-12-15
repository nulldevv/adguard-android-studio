package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) */
public final class DnsFiltersFragment$u {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lt7/a; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Ly4/p;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u.g(arg1, arg2);
        return;
    }

    /** b(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V */
    public static void b(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u.e(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(Ly4/p;Lg5/b$a;Ly4/o;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u.f(arg1, arg2, arg3);
        return;
    }

    /** e(Lkotlin/jvm/internal/G;IILandroid/content/Intent;Landroid/content/Context;Ly4/p;)V */
    public static void e(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$textSetter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 3>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    arg5 = "<anonymous parameter 4>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, arg5);
                    iA4 = -1;
                    if (arg3 != iA4) { block = 8; continue; }
                case 1:
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    oA2 = ((api.android.content.Intent) arg4).getData();
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA2 = null;
                case 4:
                    if (oA2 == null) { block = 8; continue; }
                case 5:
                    arg3 = 24;
                    if (arg2 != arg3) { block = 8; continue; }
                case 6:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.functions.Function1.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    oA1 = ((api.android.content.Intent) arg4).getData();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA1);
                case 8:
                    return;
            }
        }
    }

    /** f(Ly4/p;Lg5/b$a;Ly4/o;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "requestResult";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$c.a;
                    iA2 = ((api.java.lang.Enum) arg3).ordinal();
                    iA1 = ((int[]) arg2)[iA2];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = api.e.l.fu;
                    iA2 = api.e.l.ru;
                    i0 = api.e.l.S5;
                    api.g.DialogExtensions.a(arg1, iA1, iA2, i0);
                    block = 5; continue;
                case 4:
                    iA1 = 24;
                    ((api.y4.SceneDialog$p) arg1).h(iA1);
                case 5:
                    return;
            }
        }
    }

    /** g(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Ly4/p;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(arg1);
        o0 = api.z.EventRefererPage.AddDnsFilterDialog;
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment) arg1).K();
        ((api.M5.TelemetryViewModel) arg2).b(o0, arg1);
        return;
    }

    /** d(LC4/h;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "$this$sceneDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i6 = ((api.C4.SceneDialogPackager$h) arg1).e();
        i7 = ((api.C4.SceneDialogPackager$h) arg1).e();
        o8 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o8).$init();
        o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o1).$init();
        o0 = api.h2.u.$allocate();
        ((api.h2.u) o0).$init(o1);
        ((api.C4.SceneDialogPackager$h) arg1).f(o0);
        o0 = api.h2.v.$allocate();
        ((api.h2.v) o0).$init();
        ((api.C4.SceneDialogPackager$h) arg1).h(o0);
        o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).i;
        o0 = o9;
        o3 = o8;
        i5 = i7;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a) o0).$init(o1, o2, o3, o4, i5);
        o0 = "Import a DNS filter";
        ((api.C4.SceneDialogPackager$h) arg1).a(i6, o0, o9);
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).j;
        o5 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).k;
        o1 = o0;
        o2 = o8;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) o1).$init(o2, o3, o4, o5, i6);
        o1 = "New custom DNS filter";
        ((api.C4.SceneDialogPackager$h) arg1).a(i7, o1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).e;
        o1 = api.h2.w.$allocate();
        ((api.h2.w) o1).$init(o0);
        ((api.C4.SceneDialogPackager$h) arg1).i(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SceneDialogPackager$h.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u) self).d(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
