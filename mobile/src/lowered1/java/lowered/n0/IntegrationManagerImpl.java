package lowered.n0;

/** IntegrationManagerImpl.kt (n0.c) */
public final class IntegrationManagerImpl {
    /** Ln0/c$c; */
    public static Object r;
    /** LE1/D; */
    public Object storage;
    /** Lt7/a; */
    public Object getProtectionManager;
    /** Ln0/e; */
    public Object restartDecision;
    /** Ln0/c$b; */
    public Object assistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n0.IntegrationManagerImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n0.IntegrationManagerImpl$c) o0).$init(o1);
        api.n0.IntegrationManagerImpl.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;LE1/D;Lt7/a;Ln0/e;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object bus, Object storage, Object getProtectionManager, Object restartDecision, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "getProtectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(getProtectionManager, o0);
        o0 = "restartDecision";
        api.kotlin.jvm.internal.Intrinsics.g(restartDecision, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o7 = api.n0.IntegrationManagerImpl$a.$allocate();
        ((api.n0.IntegrationManagerImpl$a) o7).$init(storage);
        o4 = "com.adguard.vpn";
        o5 = "integration-manager";
        o6 = "Integration manager";
        o1 = self;
        o2 = context;
        o3 = bus;
        o8 = threading;
        ((api.e3.IntegrationEmbryo) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        ((api.n0.IntegrationManagerImpl) self).storage = storage;
        ((api.n0.IntegrationManagerImpl) self).getProtectionManager = getProtectionManager;
        ((api.n0.IntegrationManagerImpl) self).restartDecision = restartDecision;
        context = api.n0.IntegrationManagerImpl$b.$allocate();
        ((api.n0.IntegrationManagerImpl$b) context).$init();
        ((api.n0.IntegrationManagerImpl) self).assistant = context;
        return;
    }

    /** Ab()LC3/n; */
    public static Object Ab() throws Throwable {
        Object o0 = null;
        o0 = api.e3.IntegrationEmbryo.s6();
        return o0;
    }

    /** Bb(Ln0/c;)LE1/D; */
    public static Object Bb(Object arg1) throws Throwable {
        arg1 = ((api.n0.IntegrationManagerImpl) arg1).storage;
        return arg1;
    }

    /** Cb(Ln0/c;Le3/f;)V */
    public static void Cb(Object arg1, Object arg2) throws Throwable {
        ((api.n0.IntegrationManagerImpl) arg1).Nb(arg2);
        return;
    }

    /** Db(Ln0/c;Lu1/d$b;)V */
    public static void Db(Object arg1, Object arg2) throws Throwable {
        ((api.n0.IntegrationManagerImpl) arg1).Ob(arg2);
        return;
    }

    /** Eb(Ln0/c;Le3/h;)V */
    public static void Eb(Object arg1, Object arg2) throws Throwable {
        ((api.n0.IntegrationManagerImpl) arg1).Pb(arg2);
        return;
    }

    /** Fb(Ln0/c;)Le3/d; */
    public static Object Fb(Object arg1) throws Throwable {
        arg1 = ((api.e3.IntegrationEmbryo) arg1).xb();
        return arg1;
    }

    /** Gb(Ln0/c;)Ln0/d; */
    public static Object Gb(Object arg1) throws Throwable {
        arg1 = ((api.n0.IntegrationManagerImpl) arg1).Sb();
        return arg1;
    }

    /** yb(Ln0/c;)Lm3/e; */
    public static Object yb(Object arg1) throws Throwable {
        arg1 = ((api.e3.IntegrationEmbryo) arg1).getBus();
        return arg1;
    }

    /** zb(Ln0/c;)Lt7/a; */
    public static Object zb(Object arg1) throws Throwable {
        arg1 = ((api.n0.IntegrationManagerImpl) arg1).getProtectionManager;
        return arg1;
    }

    /** A8()Z */
    public static int A8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e3.IntegrationEmbryo) self).S2();
                    i0 = (o0 instanceof api.e3.IntegrationExistence$d ? 1 : 0);
                    o1 = ((api.n0.IntegrationManagerImpl) self).getProtectionManager;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.T0.ProtectionManager.class);
                    o1 = ((api.T0.ProtectionManager) o1).r0();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.n0.ProtectionFunctionalityState) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.n0.IntegrationManagerImpl) self).storage;
                    o2 = ((api.E1.IntegrationSettingsStorage) o2).b();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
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

    /** C7(BLandroid/os/Bundle;)V */
    public static void C7(Object self, int arg1, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
                    o0 = api.e3.IntegrationEmbryo.s6();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.e3.Utils.a(o1);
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
                    ((api.C3.Logger) o0).info(o1);
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.n0.IntegrationManagerImpl) self).Qb(bundle);
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    ((api.n0.IntegrationManagerImpl) self).Ib(bundle);
                    block = 5; continue;
                case 4:
                    oA1 = api.e3.IntegrationEmbryo.s6();
                    bundle = "The query is unknown, do nothing";
                    ((api.C3.Logger) oA1).warn(bundle);
                case 5:
                    return;
            }
        }
    }

    /** Hb(LZ/a;)V */
    public static void Hb(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    params = ((api.Z.IntegrationSettingsImpExData) params).b();
                    if (params == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) params).booleanValue();
                    o1 = ((api.n0.IntegrationManagerImpl) self).storage;
                    o1 = ((api.E1.IntegrationSettingsStorage) o1).b();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, params);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    ((api.n0.IntegrationManagerImpl) self).p4(i0);
                case 3:
                    return;
            }
        }
    }

    /** Ib(Landroid/os/Bundle;)V */
    public static void Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.BundleKey.IntegrationEnabled;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o0 = api.x3.BundleExtensions.b(arg1, o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.e3.BundleKey.IntegrationSyncLastTime;
                    o2 = ((api.e3.BundleKey) o2).getKey();
                    arg1 = api.x3.BundleExtensions.e(arg1, o2);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.n0.IntegrationManagerImpl) self).storage;
                    ((api.E1.IntegrationSettingsStorage) o2).a(o0);
                    o0 = ((api.n0.IntegrationManagerImpl) self).storage;
                    ((api.E1.IntegrationSettingsStorage) o0).d(arg1);
                    arg1 = ((api.e3.IntegrationEmbryo) self).getBus();
                    o0 = api.n0.IntegrationManager$a.$allocate();
                    ((api.n0.IntegrationManager$a) o0).$init(i1);
                    o1 = api.n0.IntegrationManager$a.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) arg1).a(o1, o0);
                    return;
                case 3:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "There is no synchronization last time inside the bundle, do not apply integration info";
                    ((api.C3.Logger) arg1).warn(o0);
                    return;
                case 4:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "There is no integration state inside the bundle, do not apply integration info";
                    ((api.C3.Logger) arg1).warn(o0);
                    return;
            }
        }
    }

    /** Jb()LZ/a; */
    public static Object Jb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Z.IntegrationSettingsImpExData.$allocate();
        o1 = ((api.n0.IntegrationManagerImpl) self).storage;
        o1 = ((api.E1.IntegrationSettingsStorage) o1).b();
        ((api.Z.IntegrationSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** Kb()J */
    public static long getSynchronizationLastTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n0.IntegrationManagerImpl) self).storage;
                    o0 = ((api.E1.IntegrationSettingsStorage) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.n0.IntegrationManagerImpl) self).assistant;
                    l0 = ((api.n0.IntegrationManagerImpl$b) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** Lb(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object Lb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n0.IntegrationManagerImpl) self).storage;
                    o0 = ((api.E1.IntegrationSettingsStorage) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.e3.BundleKey.IntegrationEnabled;
                    o1 = ((api.e3.BundleKey) o1).getKey();
                    ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
                case 2:
                    o0 = api.e3.BundleKey.IntegrationSyncLastTime;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    l1 = ((api.n0.IntegrationManagerImpl) self).getSynchronizationLastTime();
                    ((api.android.os.BaseBundle) arg1).putLong(o0, l1);
                    return arg1;
            }
        }
    }

    /** Mb(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object Mb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.n0.IntegrationManagerImpl) self).Lb(arg1);
        o0 = api.e3.BundleKey.IsCoreFunctionalityWorking;
        o0 = ((api.e3.BundleKey) o0).getKey();
        o1 = ((api.n0.IntegrationManagerImpl) self).getProtectionManager;
        o1 = ((api.t7.Functions$a) o1).invoke();
        o1 = bridge.Runtime.cast(o1, api.T0.ProtectionManager.class);
        i1 = ((api.T0.ProtectionManager) o1).z0();
        i1 = i1 ^ 1;
        ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
        return arg1;
    }

    /** Nb(Le3/f;)V */
    public static void Nb(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = api.e3.IntegrationEmbryo.s6();
        o0 = "Request \'react to Megazord disconnected\' received";
        ((api.C3.Logger) event).info(o0);
        event = ((api.e3.IntegrationEmbryo) self).getSingleThread();
        o0 = api.n0.IntegrationManagerImpl$g.$allocate();
        ((api.n0.IntegrationManagerImpl$g) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** Ob(Lu1/d$b;)V */
    public static void Ob(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.PackageReceiver$b) event).c();
                    o1 = "com.adguard.vpn";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e3.IntegrationEmbryo) self).getBus();
                    o1 = api.n0.IntegrationManager$a.$allocate();
                    i2 = ((api.n0.IntegrationManagerImpl) self).A8();
                    ((api.n0.IntegrationManager$a) o1).$init(i2);
                    o2 = api.n0.IntegrationManager$a.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                case 2:
                    o0 = ((api.u1.PackageReceiver$b) event).c();
                    i1 = ((api.u1.PackageReceiver$b) event).b();
                    event = ((api.u1.PackageReceiver$b) event).a();
                    ((api.e3.IntegrationEmbryo) self).T9(o0, i1, event);
                    return;
            }
        }
    }

    /** Pb(Le3/h;)V */
    public static void Pb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.e3.IntegrationEmbryo.s6();
        o0 = "Request \'react to synchronization is needed event\' received";
        ((api.C3.Logger) arg1).info(o0);
        arg1 = ((api.e3.IntegrationEmbryo) self).getSingleThread();
        o0 = api.n0.IntegrationManagerImpl$h.$allocate();
        ((api.n0.IntegrationManagerImpl$h) o0).$init(self);
        ((api.m3.WorkExecutor$P) arg1).d(o0);
        return;
    }

    /** Qb(Landroid/os/Bundle;)V */
    public static void Qb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.n0.IntegrationManagerImpl) self).Tb(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "Protection functionality state won\'t be created from bundle, won\'t react";
                    ((api.C3.Logger) arg1).warn(o0);
                    return;
                case 2:
                    o0 = ((api.n0.IntegrationManagerImpl) self).getProtectionManager;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.T0.ProtectionManager.class);
                    o0 = ((api.T0.ProtectionManager) o0).r0();
                    o1 = ((api.n0.IntegrationManagerImpl) self).getProtectionManager;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.T0.ProtectionManager.class);
                    i1 = ((api.T0.ProtectionManager) o1).x0();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "Protection manager doesn\'t contain functionality state (will be set a bit later), won\'t react";
                    ((api.C3.Logger) arg1).info(o0);
                    return;
                case 5:
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.e3.IntegrationEmbryo.s6();
                    o2 = "Protection manager doesn\'t contain functionality state but has been started";
                    ((api.C3.Logger) o1).info(o2);
                case 8:
                    o1 = ((api.n0.IntegrationManagerImpl) self).restartDecision;
                    iA1 = ((api.n0.ProtectionRestartDecision) o1).a(o0, arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "The new protection functionality state does not require a restart, won\'t react";
                    ((api.C3.Logger) arg1).info(o0);
                    return;
                case 10:
                    arg1 = ((api.e3.IntegrationEmbryo) self).getBus();
                    o0 = api.n0.IntegrationManager$c.a;
                    o1 = api.n0.IntegrationManager$c.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) arg1).a(o1, o0);
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "New protection functionality state is different, let\'s restart the Protection manager";
                    ((api.C3.Logger) arg1).info(o0);
                    arg1 = ((api.n0.IntegrationManagerImpl) self).getProtectionManager;
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.T0.ProtectionManager.class);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.T0.ProtectionManager.T0(arg1, i2, i0, o1);
                    return;
            }
        }
    }

    /** Rb()V */
    public static void Rb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.e3.IntegrationEmbryo.s6();
        o1 = "Request \'resynchronize protection functionality state\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.e3.IntegrationEmbryo) self).getSingleThread();
        o1 = api.n0.IntegrationManagerImpl$i.$allocate();
        ((api.n0.IntegrationManagerImpl$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Sb()Ln0/d; */
    public static Object Sb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e3.IntegrationEmbryo) self).S2();
                    i1 = (o0 instanceof api.e3.IntegrationExistence$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.e3.IntegrationEmbryo.s6();
                    o0 = ((api.e3.IntegrationExistence) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\', returning nothing";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).warn(o0);
                    return o2;
                case 2:
                    o0 = ((api.e3.IntegrationEmbryo) self).getConnection();
                    o0 = ((api.com.adguard.kit.integration.MegazordConnection) o0).m();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.e3.IntegrationEmbryo) self).U0(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 1;
                    o0 = ((api.e3.MegazordWrapper) o0).a(i1);
                    o0 = ((api.n0.IntegrationManagerImpl) self).Tb(o0);
                    return o0;
                case 6:
                    o0 = api.e3.IntegrationEmbryo.s6();
                    o1 = "Megazord not found, returning nothing";
                    ((api.C3.Logger) o0).warn(o1);
                    return o2;
            }
        }
    }

    /** Tb(Landroid/os/Bundle;)Ln0/d; */
    public static Object Tb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.BundleKey.IntegrationEnabled;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o0 = api.x3.BundleExtensions.b(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    i3 = ((api.java.lang.Boolean) o0).booleanValue();
                    o0 = api.e3.BundleKey.WorkState;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o0 = api.x3.BundleExtensions.c(arg1, o0);
                    if (o0 == null) { block = 16; continue; }
                case 2:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.com.adguard.kit.integration.WorkState.Companion;
                    i4 = 2;
                    o0 = api.x5.Countable$a.ofOrNull$default(o2, i0, o1, i4, o1);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.kit.integration.WorkState.class);
                    if (o4 == null) { block = 16; continue; }
                case 3:
                    o0 = api.e3.BundleKey.ProxyPort;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o0 = api.x3.BundleExtensions.c(arg1, o0);
                    if (o0 == null) { block = 15; continue; }
                case 4:
                    i5 = ((api.java.lang.Integer) o0).intValue();
                    o0 = api.e3.BundleKey.ProxyUsername;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o2 = api.n0.IntegrationManagerImpl$m.e;
                    o0 = api.x3.BundleExtensions.g(arg1, o0, o2);
                    o2 = "";
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o6 = o2;
                    block = 7; continue;
                case 6:
                    o6 = o0;
                case 7:
                    o0 = api.e3.BundleKey.ProxyPassword;
                    o0 = ((api.e3.BundleKey) o0).getKey();
                    o7 = api.n0.IntegrationManagerImpl$l.e;
                    arg1 = api.x3.BundleExtensions.g(arg1, o0, o7);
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
                    iA1 = api.N8.o.y(o6);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = api.N8.o.y(o7);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "Collective work requires proxy credentials inside the bundle, won\'t create the protection functionality state";
                    ((api.C3.Logger) arg1).warn(o0);
                    return o1;
                case 14:
                    arg1 = api.n0.ProtectionFunctionalityState.$allocate();
                    o2 = arg1;
                    ((api.n0.ProtectionFunctionalityState) o2).$init(i3, o4, i5, o6, o7);
                    return arg1;
                case 15:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "There is no proxy port inside the bundle, won\'t create the protection functionality state";
                    ((api.C3.Logger) arg1).warn(o0);
                    return o1;
                case 16:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "There is no work state inside the bundle, won\'t create the protection functionality state";
                    ((api.C3.Logger) arg1).warn(o0);
                    return o1;
                case 17:
                    arg1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "There is no integration state inside the bundle, won\'t create the protection functionality state";
                    ((api.C3.Logger) arg1).warn(o0);
                    return o1;
            }
        }
    }

    /** fa(B)V */
    public static void fa(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.IntegrationEmbryo.s6();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.e3.Utils.a(o1);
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
                    ((api.C3.Logger) o0).info(o1);
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.n0.IntegrationManagerImpl) self).Rb();
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "That a strange behavior. Usually, we receive integration info after entire synchronization, not unilaterally. Do nothing";
                    ((api.C3.Logger) oA1).warn(o0);
                    block = 5; continue;
                case 4:
                    oA1 = api.e3.IntegrationEmbryo.s6();
                    o0 = "The query is unknown, do nothing";
                    ((api.C3.Logger) oA1).warn(o0);
                case 5:
                    return;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z.IntegrationSettingsImpExData.class);
        ((api.n0.IntegrationManagerImpl) self).Hb(arg1);
        return;
    }

    /** o7()V */
    public static void o7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.e3.IntegrationEmbryo) self).getBus();
        o5 = api.n0.IntegrationManagerImpl$d.$allocate();
        ((api.n0.IntegrationManagerImpl$d) o5).$init(self);
        o1 = api.e3.Events$h.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o6 = ((api.e3.IntegrationEmbryo) self).getBus();
        o11 = api.n0.IntegrationManagerImpl$e.$allocate();
        ((api.n0.IntegrationManagerImpl$e) o11).$init(self);
        o0 = api.u1.PackageReceiver$b.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o0);
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.m3.Bus$e) o6).b(o7, i8, i9, i10, o11);
        o0 = ((api.e3.IntegrationEmbryo) self).getBus();
        o5 = api.n0.IntegrationManagerImpl$f.$allocate();
        ((api.n0.IntegrationManagerImpl$f) o5).$init(self);
        o1 = api.e3.Events$f.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** p4(Z)V */
    public static void p4(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.e3.IntegrationEmbryo.s6();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'set integration state\' received, state: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.e3.IntegrationEmbryo) self).getSingleThread();
        o1 = api.n0.IntegrationManagerImpl$j.$allocate();
        ((api.n0.IntegrationManagerImpl$j) o1).$init(self, arg1);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n0.IntegrationManagerImpl) self).Jb();
        return o0;
    }

    /** u8()Ln0/d; */
    public static Object u8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.e3.IntegrationEmbryo.s6();
        o1 = "Request \'synchronize protection functionality state\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.e3.IntegrationEmbryo) self).getSingleThread();
        o1 = api.n0.IntegrationManagerImpl$k.$allocate();
        ((api.n0.IntegrationManagerImpl$k) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.C5.OptionalHolder.class);
        o0 = ((api.C5.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.n0.ProtectionFunctionalityState.class);
        return o0;
    }

    /** wb(B)Landroid/os/Bundle; */
    public static Object wb(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.IntegrationEmbryo.s6();
                    o1 = api.java.lang.Byte.valueOf(arg1);
                    o1 = api.e3.Utils.a(o1);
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
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    i1 = 1;
                    if (arg1 != i1) { block = 2; continue; }
                case 1:
                    ((api.n0.IntegrationManagerImpl) self).Mb(o0);
                    block = 5; continue;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    ((api.n0.IntegrationManagerImpl) self).Lb(o0);
                    block = 5; continue;
                case 4:
                    oA1 = api.e3.IntegrationEmbryo.s6();
                    o1 = "The passed query is unknown, keep empty bundle";
                    ((api.C3.Logger) oA1).warn(o1);
                case 5:
                    return o0;
            }
        }
    }
}
