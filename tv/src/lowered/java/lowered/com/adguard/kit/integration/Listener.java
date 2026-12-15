package lowered.com.adguard.kit.integration;

/** Listener.kt (com.adguard.kit.integration.a) */
public final class Listener {
    /** Lcom/adguard/kit/integration/a$a; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    /** Lp2/K; */
    public Object singleThread;
    /** Lkotlin/jvm/functions/Function1; */
    public Object provideBundleSync;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onQueryDataChanged;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onBundleReceived;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.kit.integration.Listener$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.kit.integration.Listener$a) o0).$init(o1);
        api.com.adguard.kit.integration.Listener.g = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.com.adguard.kit.integration.Listener.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.com.adguard.kit.integration.Listener.h = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lp2/M;)V */
    public static void initialize(Object self, Object prefixForSingleThread, Object provideBundleSync, Object onQueryDataChanged, Object onBundleReceived, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "prefixForSingleThread";
        api.kotlin.jvm.internal.Intrinsics.f(prefixForSingleThread, o0);
        o0 = "provideBundleSync";
        api.kotlin.jvm.internal.Intrinsics.f(provideBundleSync, o0);
        o0 = "onQueryDataChanged";
        api.kotlin.jvm.internal.Intrinsics.f(onQueryDataChanged, o0);
        o0 = "onBundleReceived";
        api.kotlin.jvm.internal.Intrinsics.f(onBundleReceived, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(prefixForSingleThread);
        prefixForSingleThread = "-listener";
        ((api.java.lang.StringBuilder) o0).append(prefixForSingleThread);
        prefixForSingleThread = ((api.java.lang.StringBuilder) o0).$toString();
        prefixForSingleThread = ((api.p2.Threading) threading).b(prefixForSingleThread);
        ((api.com.adguard.kit.integration.Listener) self).$init(prefixForSingleThread, provideBundleSync, onQueryDataChanged, onBundleReceived);
        return;
    }

    /** <init>(Lp2/K;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize$2(Object self, Object singleThread, Object provideBundleSync, Object onQueryDataChanged, Object onBundleReceived) throws Throwable {
        ((api.com.adguard.kit.integration.MegazordListener$a) self).$init();
        ((api.com.adguard.kit.integration.Listener) self).singleThread = singleThread;
        ((api.com.adguard.kit.integration.Listener) self).provideBundleSync = provideBundleSync;
        ((api.com.adguard.kit.integration.Listener) self).onQueryDataChanged = onQueryDataChanged;
        ((api.com.adguard.kit.integration.Listener) self).onBundleReceived = onBundleReceived;
        return;
    }

    /** o0()LF2/n; */
    public static Object o0() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.kit.integration.Listener.h;
        return o0;
    }

    /** p0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function2; */
    public static Object p0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.Listener) arg1).onBundleReceived;
        return arg1;
    }

    /** q0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function1; */
    public static Object q0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.Listener) arg1).onQueryDataChanged;
        return arg1;
    }

    /** r0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function1; */
    public static Object r0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.Listener) arg1).provideBundleSync;
        return arg1;
    }

    /** g(B)Landroid/os/Bundle; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        o0 = api.com.adguard.kit.integration.Listener.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.Utils.a(o1);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'provide bundle synchronously\' received, query: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(arg1);
        o3 = " (";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.Listener) self).singleThread;
        o1 = api.com.adguard.kit.integration.Listener$d.$allocate();
        ((api.com.adguard.kit.integration.Listener$d) o1).$init(self, arg1);
        oA1 = api.p2.KitReportingExecution.a(o0, o1);
        oA1 = bridge.Runtime.cast(oA1, api.android.os.Bundle.class);
        return oA1;
    }

    /** h0(B)V */
    public static void h0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.kit.integration.Listener.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.Utils.a(o1);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'react to query data changed\' received, query: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(arg1);
        o3 = " (";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.Listener) self).singleThread;
        o1 = api.com.adguard.kit.integration.Listener$c.$allocate();
        ((api.com.adguard.kit.integration.Listener$c) o1).$init(self, arg1);
        api.p2.KitReportingExecution.a(o0, o1);
        return;
    }

    /** v(BLandroid/os/Bundle;)V */
    public static void v(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.com.adguard.kit.integration.Listener.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.Utils.a(o1);
        o2 = api.A2.BundleExtensions.d(arg2);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Request \'react to received bundle\' received, query: query: (";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o1);
        o1 = "); bundle keys: ";
        ((api.java.lang.StringBuilder) o3).append(o1);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o1 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.Listener) self).singleThread;
        o1 = api.com.adguard.kit.integration.Listener$b.$allocate();
        ((api.com.adguard.kit.integration.Listener$b) o1).$init(self, arg1, arg2);
        api.p2.KitReportingExecution.a(o0, o1);
        return;
    }
}
