package lowered.com.adguard.kit.integration;

/** com.adguard.kit.integration.a */
public final class a {
    /** Lcom/adguard/kit/integration/a$a; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    /** Lp2/K; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lkotlin/jvm/functions/Function2; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.kit.integration.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.kit.integration.a$a) o0).$init(o1);
        api.com.adguard.kit.integration.a.g = o0;
        o0 = api.F2.q.a;
        o1 = api.com.adguard.kit.integration.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.com.adguard.kit.integration.a.h = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "prefixForSingleThread";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "provideBundleSync";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "onQueryDataChanged";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "onBundleReceived";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "-listener";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.p2.M) arg5).b(arg1);
        ((api.com.adguard.kit.integration.a) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lp2/K;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.kit.integration.c$a) self).$init();
        ((api.com.adguard.kit.integration.a) self).c = arg1;
        ((api.com.adguard.kit.integration.a) self).d = arg2;
        ((api.com.adguard.kit.integration.a) self).e = arg3;
        ((api.com.adguard.kit.integration.a) self).f = arg4;
        return;
    }

    /** o0()LF2/n; */
    public static Object o0() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.kit.integration.a.h;
        return o0;
    }

    /** p0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function2; */
    public static Object p0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.a) arg1).f;
        return arg1;
    }

    /** q0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function1; */
    public static Object q0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.a) arg1).e;
        return arg1;
    }

    /** r0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function1; */
    public static Object r0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.kit.integration.a) arg1).d;
        return arg1;
    }

    /** g(B)Landroid/os/Bundle; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        o0 = api.com.adguard.kit.integration.a.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.i.a(o1);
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
        ((api.F2.n) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.a) self).c;
        o1 = api.com.adguard.kit.integration.a$d.$allocate();
        ((api.com.adguard.kit.integration.a$d) o1).$init(self, arg1);
        oA1 = api.p2.u.a(o0, o1);
        oA1 = bridge.Runtime.cast(oA1, api.android.os.Bundle.class);
        return oA1;
    }

    /** h0(B)V */
    public static void h0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.kit.integration.a.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.i.a(o1);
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
        ((api.F2.n) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.a) self).c;
        o1 = api.com.adguard.kit.integration.a$c.$allocate();
        ((api.com.adguard.kit.integration.a$c) o1).$init(self, arg1);
        api.p2.u.a(o0, o1);
        return;
    }

    /** v(BLandroid/os/Bundle;)V */
    public static void v(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.com.adguard.kit.integration.a.h;
        o1 = api.java.lang.Byte.valueOf(arg1);
        o1 = api.j2.i.a(o1);
        o2 = api.A2.c.d(arg2);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Request \'react to received bundle\' received, query: query: (";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o1);
        o1 = "); bundle keys: ";
        ((api.java.lang.StringBuilder) o3).append(o1);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o1 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.F2.n) o0).info(o1);
        o0 = ((api.com.adguard.kit.integration.a) self).c;
        o1 = api.com.adguard.kit.integration.a$b.$allocate();
        ((api.com.adguard.kit.integration.a$b) o1).$init(self, arg1, arg2);
        api.p2.u.a(o0, o1);
        return;
    }
}
