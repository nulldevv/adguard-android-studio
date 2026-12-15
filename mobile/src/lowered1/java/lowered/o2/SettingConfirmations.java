package lowered.o2;

/** SettingConfirmations.kt (o2.x0) */
public final class SettingConfirmations {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LQ0/a; */
    public Object processManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LD1/h; */
    public Object links;
    /** Lp0/a; */
    public Object localizationManager;
    /** Lm3/N; */
    public Object threading;

    /** <init>(Ly/c;LJ/i;LQ0/a;Lo/a;LZ0/a;Lcom/adguard/android/management/filtering/a;LD1/h;Lp0/a;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object httpsFilteringManager, Object processManager, Object androidPermissionManager, Object samsungPayManager, Object filteringManager, Object links, Object localizationManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(samsungPayManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.SettingConfirmations) self).dnsFilteringManager = dnsFilteringManager;
        ((api.o2.SettingConfirmations) self).httpsFilteringManager = httpsFilteringManager;
        ((api.o2.SettingConfirmations) self).processManager = processManager;
        ((api.o2.SettingConfirmations) self).androidPermissionManager = androidPermissionManager;
        ((api.o2.SettingConfirmations) self).samsungPayManager = samsungPayManager;
        ((api.o2.SettingConfirmations) self).filteringManager = filteringManager;
        ((api.o2.SettingConfirmations) self).links = links;
        ((api.o2.SettingConfirmations) self).localizationManager = localizationManager;
        ((api.o2.SettingConfirmations) self).threading = threading;
        return;
    }

    /** a(Lo2/x0;)Lo/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).androidPermissionManager;
        return arg1;
    }

    /** b(Lo2/x0;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(Lo2/x0;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).filteringManager;
        return arg1;
    }

    /** d(Lo2/x0;)LJ/i; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).httpsFilteringManager;
        return arg1;
    }

    /** e(Lo2/x0;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).links;
        return arg1;
    }

    /** f(Lo2/x0;)Lp0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).localizationManager;
        return arg1;
    }

    /** g(Lo2/x0;)LQ0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).processManager;
        return arg1;
    }

    /** h(Lo2/x0;)LZ0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).samsungPayManager;
        return arg1;
    }

    /** i(Lo2/x0;)Lm3/N; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.SettingConfirmations) arg1).threading;
        return arg1;
    }

    /** j(Lo2/w0;Lo2/z0;)V */
    public static void j(Object self, Object request, Object host) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.Intrinsics.g(request, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    request = bridge.Runtime.cast(request, api.o2.SettingConfirmationRequest$a.class);
                    iA1 = ((api.o2.SettingConfirmationRequest$a) request).b();
                    ((api.o2.SettingConfirmations) self).l(iA1, host);
                    block = 14; continue;
                case 2:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.o2.SettingConfirmations) self).n();
                    block = 14; continue;
                case 4:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.o2.SettingConfirmations) self).k(host);
                    block = 14; continue;
                case 6:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.o2.SettingConfirmations) self).m(host);
                    block = 14; continue;
                case 8:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.o2.SettingConfirmations) self).o(host);
                    block = 14; continue;
                case 10:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.o2.SettingConfirmations) self).p(host);
                    block = 14; continue;
                case 12:
                    i0 = (request instanceof api.o2.SettingConfirmationRequest$g ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    request = bridge.Runtime.cast(request, api.o2.SettingConfirmationRequest$g.class);
                    ((api.o2.SettingConfirmations) self).q(request, host);
                case 14:
                    return;
            }
        }
    }

    /** k(Lo2/z0;)V */
    public static void k(Object self, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingHost) host).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    host = ((api.o2.SettingHost) host).i();
                    if (host != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.o2.SettingConfirmations$a.$allocate();
                    ((api.o2.SettingConfirmations$a) o1).$init(o0, host);
                    api.b2.RelatedToWatchdogExtension.a(self, o0, host, o1);
                    return;
            }
        }
    }

    /** l(ILo2/z0;)V */
    public static void l(Object self, int filterId, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.OutcomeDelivery$o.a;
        o0 = ((api.o2.OutcomeDelivery$o) o0).b();
        o1 = api.o2.SettingConfirmations$b.$allocate();
        ((api.o2.SettingConfirmations$b) o1).$init(self, filterId, host);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Lo2/z0;)V */
    public static void m(Object self, Object host) throws Throwable {
        host = ((api.o2.SettingHost) host).c();
        api.b2.HttpsCertificateActivation.a(host);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.OutcomeDelivery$o.a;
        o0 = ((api.o2.OutcomeDelivery$o) o0).b();
        o1 = api.o2.SettingConfirmations$c.$allocate();
        ((api.o2.SettingConfirmations$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Lo2/z0;)V */
    public static void o(Object self, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.OutcomeDelivery$o.a;
        o0 = ((api.o2.OutcomeDelivery$o) o0).b();
        o1 = api.o2.SettingConfirmations$d.$allocate();
        ((api.o2.SettingConfirmations$d) o1).$init(self, host);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(Lo2/z0;)V */
    public static void p(Object self, Object host) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.o2.SettingHost) host).k();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    host = ((api.o2.SettingHost) host).b();
                    if (host == null) { block = 4; continue; }
                case 3:
                    api.x3.BundleExtensions.i(o3, host);
                case 4:
                    o0 = api.g5.Navigation.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    return;
            }
        }
    }

    /** q(Lo2/w0$g;Lo2/z0;)V */
    public static void q(Object self, Object request, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o2.OutcomeDelivery$o.a;
        o0 = ((api.o2.OutcomeDelivery$o) o0).b();
        o1 = api.o2.SettingConfirmations$e.$allocate();
        ((api.o2.SettingConfirmations$e) o1).$init(self, host, request);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
