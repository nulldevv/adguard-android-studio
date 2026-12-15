package lowered.i0;

/** IntegrationManagerImpl.kt (i0.d) */
public final class IntegrationManagerImpl {
    /** Li0/d$c; */
    public static Object r;
    /** Lt1/D; */
    public Object storage;
    /** LB6/a; */
    public Object getProtectionManager;
    /** Li0/f; */
    public Object restartDecision;
    /** Li0/d$b; */
    public Object assistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i0.IntegrationManagerImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i0.IntegrationManagerImpl$c) o0).$init(o1);
        api.i0.IntegrationManagerImpl.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;Lt1/D;LB6/a;Li0/f;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object bus, Object storage, Object getProtectionManager, Object restartDecision, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "getProtectionManager";
        api.kotlin.jvm.internal.Intrinsics.f(getProtectionManager, o0);
        o0 = "restartDecision";
        api.kotlin.jvm.internal.Intrinsics.f(restartDecision, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o7 = api.i0.IntegrationManagerImpl$a.$allocate();
        ((api.i0.IntegrationManagerImpl$a) o7).$init(storage);
        o4 = "com.adguard.vpn";
        o5 = "integration-manager";
        o6 = "Integration manager";
        o1 = self;
        o2 = context;
        o3 = bus;
        o8 = threading;
        ((api.j2.IntegrationEmbryo) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        ((api.i0.IntegrationManagerImpl) self).storage = storage;
        ((api.i0.IntegrationManagerImpl) self).getProtectionManager = getProtectionManager;
        ((api.i0.IntegrationManagerImpl) self).restartDecision = restartDecision;
        context = api.i0.IntegrationManagerImpl$b.$allocate();
        ((api.i0.IntegrationManagerImpl$b) context).$init();
        ((api.i0.IntegrationManagerImpl) self).assistant = context;
        return;
    }

    /** h2(Li0/d;)Lp2/e; */
    public static Object h2(Object arg1) throws Throwable {
        arg1 = ((api.j2.IntegrationEmbryo) arg1).getBus();
        return arg1;
    }

    /** i2(Li0/d;)LB6/a; */
    public static Object i2(Object arg1) throws Throwable {
        arg1 = ((api.i0.IntegrationManagerImpl) arg1).getProtectionManager;
        return arg1;
    }

    /** j2()LF2/n; */
    public static Object j2() throws Throwable {
        Object o0 = null;
        o0 = api.j2.IntegrationEmbryo.Z1();
        return o0;
    }

    /** k2(Li0/d;)Lt1/D; */
    public static Object k2(Object arg1) throws Throwable {
        arg1 = ((api.i0.IntegrationManagerImpl) arg1).storage;
        return arg1;
    }

    /** l2(Li0/d;Lj2/f;)V */
    public static void l2(Object arg1, Object arg2) throws Throwable {
        ((api.i0.IntegrationManagerImpl) arg1).v2(arg2);
        return;
    }

    /** m2(Li0/d;Ll1/d$b;)V */
    public static void m2(Object arg1, Object arg2) throws Throwable {
        ((api.i0.IntegrationManagerImpl) arg1).w2(arg2);
        return;
    }

    /** n2(Li0/d;Lj2/h;)V */
    public static void n2(Object arg1, Object arg2) throws Throwable {
        ((api.i0.IntegrationManagerImpl) arg1).x2(arg2);
        return;
    }

    /** o2(Li0/d;)Lj2/d; */
    public static Object o2(Object arg1) throws Throwable {
        arg1 = ((api.j2.IntegrationEmbryo) arg1).g2();
        return arg1;
    }

    /** p2(Li0/d;)Li0/e; */
    public static Object p2(Object arg1) throws Throwable {
        arg1 = ((api.i0.IntegrationManagerImpl) arg1).A2();
        return arg1;
    }

    /** A2()Li0/e; */
    public static Object A2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j2.IntegrationEmbryo) self).X1();
                    i1 = (o0 instanceof api.j2.IntegrationExistence$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = ((api.j2.IntegrationExistence) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\', returning nothing";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).warn(o0);
                    return o2;
                case 2:
                    o0 = ((api.j2.IntegrationEmbryo) self).getConnection();
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection) o0).m();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.j2.IntegrationEmbryo) self).S1(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 1;
                    o0 = ((api.j2.MegazordWrapper) o0).a(i1);
                    o0 = ((api.i0.IntegrationManagerImpl) self).B2(o0);
                    return o0;
                case 6:
                    o0 = api.j2.IntegrationEmbryo.Z1();
                    o1 = "Megazord not found, returning nothing";
                    ((api.F2.Logger) o0).warn(o1);
                    return o2;
            }
        }
    }

    /** B2(Landroid/os/Bundle;)Li0/e; */
    public static Object B2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.BundleKey.IntegrationEnabled;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o0 = api.A2.BundleExtensions.b(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    i3 = ((api.java.lang.Boolean) o0).booleanValue();
                    o0 = api.j2.BundleKey.WorkState;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o0 = api.A2.BundleExtensions.c(arg1, o0);
                    if (o0 == null) { block = 16; continue; }
                case 2:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.com.adguard.kit.integration.WorkState.Companion;
                    i4 = 2;
                    o0 = api.t4.Countable$a.ofOrNull$default(o2, i0, o1, i4, o1);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.kit.integration.WorkState.class);
                    if (o4 == null) { block = 16; continue; }
                case 3:
                    o0 = api.j2.BundleKey.ProxyPort;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o0 = api.A2.BundleExtensions.c(arg1, o0);
                    if (o0 == null) { block = 15; continue; }
                case 4:
                    i5 = ((api.java.lang.Integer) o0).intValue();
                    o0 = api.j2.BundleKey.ProxyUsername;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o2 = api.i0.IntegrationManagerImpl$m.e;
                    o0 = api.A2.BundleExtensions.f(arg1, o0, o2);
                    o2 = "";
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o6 = o2;
                    block = 7; continue;
                case 6:
                    o6 = o0;
                case 7:
                    o0 = api.j2.BundleKey.ProxyPassword;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o7 = api.i0.IntegrationManagerImpl$l.e;
                    arg1 = api.A2.BundleExtensions.f(arg1, o0, o7);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    o7 = o2;
                    block = 10; continue;
                case 9:
                    o7 = arg1;
                case 10:
                    arg1 = api.com.adguard.kit.integration.WorkState.CollectiveWork;
                    if (o4 != arg1) { block = 14; continue; }
                case 11:
                    iA1 = api.V7.o.y(o6);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = api.V7.o.y(o7);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "Collective work requires proxy credentials inside the bundle, won\'t create the protection functionality state";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
                case 14:
                    arg1 = api.i0.ProtectionFunctionalityState.$allocate();
                    o2 = arg1;
                    ((api.i0.ProtectionFunctionalityState) o2).$init(i3, o4, i5, o6, o7);
                    return arg1;
                case 15:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "There is no proxy port inside the bundle, won\'t create the protection functionality state";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
                case 16:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "There is no work state inside the bundle, won\'t create the protection functionality state";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
                case 17:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "There is no integration state inside the bundle, won\'t create the protection functionality state";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.IntegrationManagerImpl) self).r2();
        return o0;
    }

    /** b2()V */
    public static void b2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.j2.IntegrationEmbryo) self).getBus();
        o5 = api.i0.IntegrationManagerImpl$d.$allocate();
        ((api.i0.IntegrationManagerImpl$d) o5).$init(self);
        o1 = api.j2.Events$h.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        o6 = ((api.j2.IntegrationEmbryo) self).getBus();
        o11 = api.i0.IntegrationManagerImpl$e.$allocate();
        ((api.i0.IntegrationManagerImpl$e) o11).$init(self);
        o0 = api.l1.PackageReceiver$b.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o0);
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.p2.Bus) o6).c(o7, i8, i9, i10, o11);
        o0 = ((api.j2.IntegrationEmbryo) self).getBus();
        o5 = api.i0.IntegrationManagerImpl$f.$allocate();
        ((api.i0.IntegrationManagerImpl$f) o5).$init(self);
        o1 = api.j2.Events$f.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        return;
    }

    /** c2(BLandroid/os/Bundle;)V */
    public static void c2(Object self, int arg1, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
                    o0 = api.j2.IntegrationEmbryo.Z1();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.j2.Utils.a(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Data by query ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ") received, let\'s handle on it";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.i0.IntegrationManagerImpl) self).y2(bundle);
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    ((api.i0.IntegrationManagerImpl) self).q2(bundle);
                    block = 5; continue;
                case 4:
                    oA1 = api.j2.IntegrationEmbryo.Z1();
                    bundle = "The query is unknown, do nothing";
                    ((api.F2.Logger) oA1).warn(bundle);
                case 5:
                    return;
            }
        }
    }

    /** e2(B)V */
    public static void e2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.IntegrationEmbryo.Z1();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.j2.Utils.a(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Data by query ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ") has been changed, let\'s react to it";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.i0.IntegrationManagerImpl) self).z2();
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "That a strange behavior. Usually, we receive integration info after entire synchronization, not unilaterally. Do nothing";
                    ((api.F2.Logger) oA1).warn(o0);
                    block = 5; continue;
                case 4:
                    oA1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "The query is unknown, do nothing";
                    ((api.F2.Logger) oA1).warn(o0);
                case 5:
                    return;
            }
        }
    }

    /** f2(B)Landroid/os/Bundle; */
    public static Object f2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.IntegrationEmbryo.Z1();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.j2.Utils.a(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The passed query is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "). Let\'s provide bundle for it";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    i1 = 1;
                    if (arg1 != i1) { block = 2; continue; }
                case 1:
                    ((api.i0.IntegrationManagerImpl) self).u2(o0);
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    ((api.i0.IntegrationManagerImpl) self).t2(o0);
                    block = 5; continue;
                case 4:
                    oA1 = api.j2.IntegrationEmbryo.Z1();
                    o1 = "The passed query is unknown, keep empty bundle";
                    ((api.F2.Logger) oA1).warn(o1);
                case 5:
                    return o0;
            }
        }
    }

    /** q2(Landroid/os/Bundle;)V */
    public static void q2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.BundleKey.IntegrationEnabled;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    o0 = api.A2.BundleExtensions.b(arg1, o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.j2.BundleKey.IntegrationSyncLastTime;
                    o2 = ((api.j2.BundleKey) o2).getKey();
                    arg1 = api.A2.BundleExtensions.e(arg1, o2);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.i0.IntegrationManagerImpl) self).storage;
                    ((api.t1.IntegrationSettingsStorage) o2).a(o0);
                    o0 = ((api.i0.IntegrationManagerImpl) self).storage;
                    ((api.t1.IntegrationSettingsStorage) o0).d(arg1);
                    arg1 = ((api.j2.IntegrationEmbryo) self).getBus();
                    o0 = api.i0.IntegrationManager$a.$allocate();
                    ((api.i0.IntegrationManager$a) o0).$init(i1);
                    o1 = api.i0.IntegrationManager$a.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.p2.Bus) arg1).b(o1, o0);
                    return;
                case 3:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "There is no synchronization last time inside the bundle, do not apply integration info";
                    ((api.F2.Logger) arg1).warn(o0);
                    return;
                case 4:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "There is no integration state inside the bundle, do not apply integration info";
                    ((api.F2.Logger) arg1).warn(o0);
                    return;
            }
        }
    }

    /** r2()LV/a; */
    public static Object r2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.V.IntegrationSettingsImpExData.$allocate();
        o1 = ((api.i0.IntegrationManagerImpl) self).storage;
        o1 = ((api.t1.IntegrationSettingsStorage) o1).b();
        ((api.V.IntegrationSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** s2()J */
    public static long getSynchronizationLastTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i0.IntegrationManagerImpl) self).storage;
                    o0 = ((api.t1.IntegrationSettingsStorage) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.i0.IntegrationManagerImpl) self).assistant;
                    l0 = ((api.i0.IntegrationManagerImpl$b) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** t1()Li0/e; */
    public static Object t1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.j2.IntegrationEmbryo.Z1();
        o1 = "Request \'synchronize protection functionality state\' received";
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.j2.IntegrationEmbryo) self).getSingleThread();
        o1 = api.i0.IntegrationManagerImpl$k.$allocate();
        ((api.i0.IntegrationManagerImpl$k) o1).$init(self);
        o0 = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.y4.OptionalHolder.class);
        o0 = ((api.y4.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.i0.ProtectionFunctionalityState.class);
        return o0;
    }

    /** t2(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object t2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i0.IntegrationManagerImpl) self).storage;
                    o0 = ((api.t1.IntegrationSettingsStorage) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.j2.BundleKey.IntegrationEnabled;
                    o1 = ((api.j2.BundleKey) o1).getKey();
                    ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
                case 2:
                    o0 = api.j2.BundleKey.IntegrationSyncLastTime;
                    o0 = ((api.j2.BundleKey) o0).getKey();
                    l1 = ((api.i0.IntegrationManagerImpl) self).getSynchronizationLastTime();
                    ((api.android.os.BaseBundle) arg1).putLong(o0, l1);
                    return arg1;
            }
        }
    }

    /** u1()Z */
    public static int u1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j2.IntegrationEmbryo) self).X1();
                    i0 = (o0 instanceof api.j2.IntegrationExistence$d ? 1 : 0);
                    o1 = ((api.i0.IntegrationManagerImpl) self).getProtectionManager;
                    o1 = ((api.B6.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.N0.ProtectionManager.class);
                    o1 = ((api.N0.ProtectionManager) o1).r0();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.i0.ProtectionFunctionalityState) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.i0.IntegrationManagerImpl) self).storage;
                    o2 = ((api.t1.IntegrationSettingsStorage) o2).b();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Boolean) o1).booleanValue();
                case 5:
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** u2(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object u2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.i0.IntegrationManagerImpl) self).t2(arg1);
        o0 = api.j2.BundleKey.IsCoreFunctionalityWorking;
        o0 = ((api.j2.BundleKey) o0).getKey();
        o1 = ((api.i0.IntegrationManagerImpl) self).getProtectionManager;
        o1 = ((api.B6.Functions$a) o1).invoke();
        o1 = bridge.Runtime.cast(o1, api.N0.ProtectionManager.class);
        i1 = ((api.N0.ProtectionManager) o1).z0();
        i1 = i1 ^ 1;
        ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
        return arg1;
    }

    /** v2(Lj2/f;)V */
    public static void v2(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = api.j2.IntegrationEmbryo.Z1();
        o0 = "Request \'react to Megazord disconnected\' received";
        ((api.F2.Logger) event).info(o0);
        event = ((api.j2.IntegrationEmbryo) self).getSingleThread();
        o0 = api.i0.IntegrationManagerImpl$g.$allocate();
        ((api.i0.IntegrationManagerImpl$g) o0).$init(self);
        ((api.p2.WorkExecutor$O) event).a(o0);
        return;
    }

    /** w2(Ll1/d$b;)V */
    public static void w2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.PackageReceiver$b) event).c();
                    o1 = "com.adguard.vpn";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.j2.IntegrationEmbryo) self).getBus();
                    o1 = api.i0.IntegrationManager$a.$allocate();
                    i2 = ((api.i0.IntegrationManagerImpl) self).u1();
                    ((api.i0.IntegrationManager$a) o1).$init(i2);
                    o2 = api.i0.IntegrationManager$a.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.p2.Bus) o0).b(o2, o1);
                case 2:
                    o0 = ((api.l1.PackageReceiver$b) event).c();
                    i1 = ((api.l1.PackageReceiver$b) event).b();
                    event = ((api.l1.PackageReceiver$b) event).a();
                    ((api.j2.IntegrationEmbryo) self).d2(o0, i1, event);
                    return;
            }
        }
    }

    /** x1()Z */
    public static int x1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.i0.IntegrationManagerImpl) self).storage;
        o0 = ((api.t1.IntegrationSettingsStorage) o0).b();
        o1 = api.java.lang.Boolean.FALSE;
        i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
        return i0;
    }

    /** x2(Lj2/h;)V */
    public static void x2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.j2.IntegrationEmbryo.Z1();
        o0 = "Request \'react to synchronization is needed event\' received";
        ((api.F2.Logger) arg1).info(o0);
        arg1 = ((api.j2.IntegrationEmbryo) self).getSingleThread();
        o0 = api.i0.IntegrationManagerImpl$h.$allocate();
        ((api.i0.IntegrationManagerImpl$h) o0).$init(self);
        ((api.p2.WorkExecutor$O) arg1).a(o0);
        return;
    }

    /** y0(Z)V */
    public static void y0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.j2.IntegrationEmbryo.Z1();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'set integration state\' received, state: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$3(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.j2.IntegrationEmbryo) self).getSingleThread();
        o1 = api.i0.IntegrationManagerImpl$j.$allocate();
        ((api.i0.IntegrationManagerImpl$j) o1).$init(self, arg1);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** y2(Landroid/os/Bundle;)V */
    public static void y2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.i0.IntegrationManagerImpl) self).B2(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "Protection functionality state won\'t be created from bundle, won\'t react";
                    ((api.F2.Logger) arg1).warn(o0);
                    return;
                case 2:
                    o0 = ((api.i0.IntegrationManagerImpl) self).getProtectionManager;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.N0.ProtectionManager.class);
                    o0 = ((api.N0.ProtectionManager) o0).r0();
                    o1 = ((api.i0.IntegrationManagerImpl) self).getProtectionManager;
                    o1 = ((api.B6.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.N0.ProtectionManager.class);
                    i1 = ((api.N0.ProtectionManager) o1).x0();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "Protection manager doesn\'t contain functionality state (will be set a bit later), won\'t react";
                    ((api.F2.Logger) arg1).info(o0);
                    return;
                case 5:
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.j2.IntegrationEmbryo.Z1();
                    o2 = "Protection manager doesn\'t contain functionality state but has been started";
                    ((api.F2.Logger) o1).info(o2);
                case 8:
                    o1 = ((api.i0.IntegrationManagerImpl) self).restartDecision;
                    iA1 = ((api.i0.ProtectionRestartDecision) o1).a(o0, arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "The new protection functionality state does not require a restart, won\'t react";
                    ((api.F2.Logger) arg1).info(o0);
                    return;
                case 10:
                    arg1 = ((api.j2.IntegrationEmbryo) self).getBus();
                    o0 = api.i0.IntegrationManager$c.a;
                    o1 = api.i0.IntegrationManager$c.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.p2.Bus) arg1).b(o1, o0);
                    arg1 = api.j2.IntegrationEmbryo.Z1();
                    o0 = "New protection functionality state is different, let\'s restart the Protection manager";
                    ((api.F2.Logger) arg1).info(o0);
                    arg1 = ((api.i0.IntegrationManagerImpl) self).getProtectionManager;
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.N0.ProtectionManager.class);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.N0.ProtectionManager.T0(arg1, i2, i0, o1);
                    return;
            }
        }
    }

    /** z2()V */
    public static void z2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.j2.IntegrationEmbryo.Z1();
        o1 = "Request \'resynchronize protection functionality state\' received";
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.j2.IntegrationEmbryo) self).getSingleThread();
        o1 = api.i0.IntegrationManagerImpl$i.$allocate();
        ((api.i0.IntegrationManagerImpl$i) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }
}
