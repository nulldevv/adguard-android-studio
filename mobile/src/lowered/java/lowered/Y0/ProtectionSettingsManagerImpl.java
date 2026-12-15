package lowered.Y0;

/** ProtectionSettingsManagerImpl.kt (Y0.f) */
public final class ProtectionSettingsManagerImpl {
    /** LY0/f$b; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** LE1/P; */
    public Object storage;
    /** La1/a; */
    public Object settingsManager;
    /** LY0/d; */
    public Object assistant;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y0.ProtectionSettingsManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Y0.ProtectionSettingsManagerImpl$b) o0).$init(o1);
        api.Y0.ProtectionSettingsManagerImpl.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.Y0.ProtectionSettingsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.Y0.ProtectionSettingsManagerImpl.h = o0;
        return;
    }

    /** <init>(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object settingsManager, Object assistant, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(assistant, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Y0.ProtectionSettingsManagerImpl) self).storage = storage;
        ((api.Y0.ProtectionSettingsManagerImpl) self).settingsManager = settingsManager;
        ((api.Y0.ProtectionSettingsManagerImpl) self).assistant = assistant;
        storage = "protection-settings-manager-initialization";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.Y0.ProtectionSettingsManagerImpl) self).singleThread = storage;
        settingsManager = api.Y0.ProtectionSettingsManagerImpl$a.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$a) settingsManager).$init(self, bus);
        ((api.m3.WorkExecutor$P) storage).d(settingsManager);
        return;
    }

    /** D(LY0/f;Le4/b;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.Y0.ProtectionSettingsManagerImpl) arg1).N6(arg2);
        return;
    }

    /** N6(Le4/b;)V */
    public static void N6(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e4.StorageChanged) event).a();
                    i1 = (o0 instanceof api.z1.StorageKey ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.z1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.Y0.ProtectionSettingsManagerImpl.h;
                    event = ((api.e4.StorageChanged) event).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown storage key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(event);
                    event = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(event);
                    return;
                case 5:
                    event = api.Y0.ProtectionSettingsManagerImpl$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) event)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 6:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 7:
                    i0 = 3;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).zb();
                case 10:
                    return;
            }
        }
    }

    /** R0(LY0/f;)V */
    public static void R0(Object arg1) throws Throwable {
        ((api.Y0.ProtectionSettingsManagerImpl) arg1).zb();
        return;
    }

    /** o7(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z */
    public static int o7(Object self, Object value, Object write) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) value).longValue();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** z()LC3/n; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.Y0.ProtectionSettingsManagerImpl.h;
        return o0;
    }

    /** A5(LY0/f$c;)Ljava/lang/String; */
    public static Object A5(Object self, Object list) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y0.ProtectionSettingsManagerImpl$d.c;
                    iA1 = ((api.java.lang.Enum) list).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions.txt";
                    block = 7; continue;
                case 4:
                    list = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) list).$init();
                    throw (Throwable) list;
                case 5:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt";
                    block = 7; continue;
                case 6:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt";
                case 7:
                    return list;
            }
        }
    }

    /** Ab(Ljava/lang/Long;)V */
    public static void Ab(Object self, Object value) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    l1 = ((api.Y0.ProtectionSettingsManagerAssistant) value).j();
                    value = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.ProtectionSettingsStorage) o0).B3(value);
                    return;
            }
        }
    }

    /** Ba()V */
    public static void Ba(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).K3(o1);
        return;
    }

    /** Bb(Ljava/lang/Long;)V */
    public static void Bb(Object self, Object value) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    l1 = ((api.Y0.ProtectionSettingsManagerAssistant) value).a();
                    value = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.ProtectionSettingsStorage) o0).C3(value);
                    return;
            }
        }
    }

    /** C7(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int C7(Object self, Object value, Object isValid, Object write) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(value, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    value = ((api.java.lang.Iterable) value).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) value).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.N8.o.c1(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    value = api.x3.StringListExtensions.b(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    value = ((api.java.lang.Iterable) value).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) value).hasNext();
                    i9 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) value).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.N8.o.y(o3);
                    i3 = i3 ^ i9;
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 7:
                    value = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) value).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = ((api.kotlin.jvm.functions.Function1) isValid).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 != 0) { block = 8; continue; }
                case 10:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 11:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "\n";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    value = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    return i9;
            }
        }
    }

    /** Cb(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode; */
    public static Object Cb(Object self, Object requestedMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.Scp343.a;
                    o0 = ((api.I5.Scp343) o0).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    o2 = api.k3.AndroidVersion.a;
                    i2 = ((api.k3.AndroidVersion) o2).isAndroidQOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return requestedMode;
                case 2:
                    o0 = api.Y0.ProtectionSettingsManagerImpl$d.b;
                    i3 = ((api.java.lang.Enum) requestedMode).ordinal();
                    i0 = ((int[]) o0)[i3];
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 3;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    requestedMode = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    block = 9; continue;
                case 7:
                    requestedMode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) requestedMode).$init();
                    throw (Throwable) requestedMode;
                case 8:
                    requestedMode = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                case 9:
                    return requestedMode;
            }
        }
    }

    /** F1()Z */
    public static int getIpv6FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).F1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** F7()V */
    public static void F7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).y3(o1);
        return;
    }

    /** G9(Z)V */
    public static void setIpv6FilteringEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).z3(oA1);
        return;
    }

    /** I6(Z)V */
    public static void setLastTimeProtectionEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).H3(oA1);
        return;
    }

    /** K0()I */
    public static int getTcpKeepAliveIdleTimeSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).K0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** K1()Le0/a; */
    public static Object K1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l11 = 0L, l12 = 0L;
        o17 = api.e0.ProtectionSettingsImpExData.$allocate();
        o0 = o17;
        o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getPortRanges();
        i2 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRemovedHtmlLogEnabled();
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.Y0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
        o3 = api.java.lang.Boolean.valueOf(i3);
        o4 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedPackagesAndUids();
        o5 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv4Routes();
        o6 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv6Routes();
        i7 = ((api.Y0.ProtectionSettingsManagerImpl) self).getIpv6FilteringEnabled();
        o7 = api.java.lang.Boolean.valueOf(i7);
        i8 = ((api.Y0.ProtectionSettingsManagerImpl) self).getReconfigureAutoProxyOnNetworkChange();
        o8 = api.java.lang.Boolean.valueOf(i8);
        i9 = ((api.Y0.ProtectionSettingsManagerImpl) self).getProxyPort();
        o9 = api.java.lang.Integer.valueOf(i9);
        o10 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRoutingMode();
        l11 = ((api.Y0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryDelay();
        o11 = api.java.lang.Long.valueOf(l11);
        l12 = ((api.Y0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryRescheduleDelay();
        o12 = api.java.lang.Long.valueOf(l12);
        o13 = ((api.Y0.ProtectionSettingsManagerImpl) self).getQuicBypassPackages();
        i14 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveProbes();
        o14 = api.java.lang.Boolean.valueOf(i14);
        i15 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveIdleTimeSeconds();
        o15 = api.java.lang.Integer.valueOf(i15);
        i16 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveTimeoutSeconds();
        o16 = api.java.lang.Integer.valueOf(i16);
        ((api.e0.ProtectionSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }

    /** L1()Ljava/lang/String; */
    public static Object getExcludedPackagesAndUids(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).L1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).O2();
                case 2:
                    return o0;
            }
        }
    }

    /** La()V */
    public static void La(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).w0(o1);
        return;
    }

    /** N9(Z)V */
    public static void setScriptletsDebuggingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).A3(oA1);
        return;
    }

    /** O()Z */
    public static int getTcpKeepAliveProbes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).O();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).f();
                case 3:
                    return i0;
            }
        }
    }

    /** O2()Ljava/lang/String; */
    public static Object O2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = "/preset/pkg_exclusions.txt";
                    o0 = ((api.x5.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** O4()V */
    public static void O4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).z3(o1);
        return;
    }

    /** O7()V */
    public static void O7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).I3(o1);
        return;
    }

    /** Q1()Z */
    public static int getRemovedHtmlLogEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).Q1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).i();
                case 3:
                    return i0;
            }
        }
    }

    /** Q9()V */
    public static void Q9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).B3(o1);
        return;
    }

    /** R2()LY0/c$b; */
    public static Object R2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o9 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o9 = api.Y0.ProtectionSettingsManager$b.$allocate();
        i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getProxyPort();
        o2 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRoutingMode();
        i3 = ((api.Y0.ProtectionSettingsManagerImpl) self).getIpv6FilteringEnabled();
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv4Routes();
        o4 = api.x3.CharSequenceExtensions.c(o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv6Routes();
        o5 = api.x3.CharSequenceExtensions.c(o0);
        i6 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveProbes();
        i7 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveIdleTimeSeconds();
        i8 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveTimeoutSeconds();
        o0 = o9;
        ((api.Y0.ProtectionSettingsManager$b) o0).$init(i1, o2, i3, o4, o5, i6, i7, i8);
        return o9;
    }

    /** Ra()V */
    public static void Ra(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).F3(o1);
        return;
    }

    /** S2()Ljava/lang/String; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = "/preset/quic_pkg_exclusions.txt";
                    o0 = ((api.x5.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** S9()V */
    public static void S9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).C3(o1);
        return;
    }

    /** T1()Z */
    public static int getScriptletsDebuggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).T1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).h();
                case 3:
                    return i0;
            }
        }
    }

    /** T3(Z)V */
    public static void setTcpKeepAliveProbes(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).I3(oA1);
        return;
    }

    /** T9(Ljava/lang/String;)V */
    public static void setExcludedIPv4Routes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        ((api.E1.ProtectionSettingsStorage) o0).G3(arg1);
        return;
    }

    /** U0(Le0/a;)V */
    public static void U0(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getPortRanges();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getPortRanges();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).wb(o0);
                case 3:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getRemovedHtmlLogEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRemovedHtmlLogEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setRemovedHtmlLogEnabled(i0);
                case 6:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getScriptletsDebuggingEnabled();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setScriptletsDebuggingEnabled(i0);
                case 9:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getExcludedPackagesAndUids();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedPackagesAndUids();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setExcludedPackagesAndUids(o0);
                case 12:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getProxyPort();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getProxyPort();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setProxyPort(i0);
                case 15:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getRoutingMode();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).Cb(o0);
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRoutingMode();
                    if (o1 == o0) { block = 18; continue; }
                case 17:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setRoutingMode(o0);
                case 18:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getVpnRevocationRecoveryDelay();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.Y0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryDelay();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.Y0.ProtectionSettingsManagerImpl) self).Ab(o0);
                case 21:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getVpnRevocationRecoveryRescheduleDelay();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.Y0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryRescheduleDelay();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.Y0.ProtectionSettingsManagerImpl) self).Bb(o0);
                case 24:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getQuicBypassPackages();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getQuicBypassPackages();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setQuicBypassPackages(o0);
                case 27:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getExcludedIPv4Routes();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv4Routes();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setExcludedIPv4Routes(o0);
                case 30:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getExcludedIPv6Routes();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getExcludedIPv6Routes();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setExcludedIPv6Routes(o0);
                case 33:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getIpv6FilteringEnabled();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getIpv6FilteringEnabled();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setIpv6FilteringEnabled(i0);
                case 36:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getReconfigureAutoProxyOnNetworkChange();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getReconfigureAutoProxyOnNetworkChange();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setReconfigureAutoProxyOnNetworkChange(i0);
                case 39:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getTcpKeepAliveProbes();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveProbes();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setTcpKeepAliveProbes(i0);
                case 42:
                    o0 = ((api.e0.ProtectionSettingsImpExData) params).getTcpKeepAliveIdleTimeSeconds();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveIdleTimeSeconds();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setTcpKeepAliveIdleTimeSeconds(i0);
                case 45:
                    params = ((api.e0.ProtectionSettingsImpExData) params).getTcpKeepAliveTimeoutSeconds();
                    if (params == null) { block = 48; continue; }
                case 46:
                    iA1 = ((api.java.lang.Number) params).intValue();
                    i0 = ((api.Y0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveTimeoutSeconds();
                    if (i0 == iA1) { block = 48; continue; }
                case 47:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setTcpKeepAliveTimeoutSeconds(iA1);
                case 48:
                    return;
            }
        }
    }

    /** U9()V */
    public static void U9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).D3(o1);
        return;
    }

    /** V()I */
    public static int getTcpKeepAliveTimeoutSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).V();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** X()Ljava/lang/String; */
    public static Object getQuicBypassPackages(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).X();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).S2();
                case 2:
                    return o0;
            }
        }
    }

    /** X8()V */
    public static void X8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).x3(o1);
        return;
    }

    /** Y8(Ljava/util/List;)LY0/a; */
    public static Object Y8(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    value = ((api.java.lang.Iterable) value).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) value).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.x3.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    value = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) value).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = "..";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.N8.o.D0(o2, o3, i4, i5, i6, o7);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.N8.o.m(o3);
                    if (o3 == null) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 10:
                    i1 = ((api.java.util.List) o2).size();
                    i3 = 2;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    value = api.Y0.PortRangesWriteResult.IncorrectSyntax;
                    return value;
                case 12:
                    i1 = ((api.java.util.Collection) o2).isEmpty();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    if (i3 < 0) { block = 18; continue; }
                case 17:
                    i4 = 65535;
                    if (i3 <= i4) { block = 15; continue; }
                case 18:
                    value = api.Y0.PortRangesWriteResult.ValueOutOfRange;
                    return value;
                case 19:
                    i1 = 0;
                    o1 = null;
                    o3 = ((api.java.util.List) o2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i4 = 1;
                    o5 = ((api.java.util.List) o2).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    if (i3 < i5) { block = 21; continue; }
                case 20:
                    value = api.Y0.PortRangesWriteResult.FirstPortGreater;
                    return value;
                case 21:
                    o3 = api.z1.PortRange.$allocate();
                    o1 = ((api.java.util.List) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o2 = ((api.java.util.List) o2).get(i4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.z1.PortRange) o3).$init(i1, i2);
                    ((api.java.util.Collection) value).add(o3);
                    block = 5; continue;
                case 22:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).wb(value);
                    value = api.Y0.PortRangesWriteResult.Written;
                    return value;
            }
        }
    }

    /** Ya()V */
    public static void Ya(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).b3(o1);
        return;
    }

    /** b2(Ljava/lang/String;)V */
    public static void setExcludedPackagesAndUids(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        ((api.E1.ProtectionSettingsStorage) o0).b2(arg1);
        return;
    }

    /** b3(Lcom/adguard/android/storage/RoutingMode;)V */
    public static void setRoutingMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        ((api.E1.ProtectionSettingsStorage) o0).b3(arg1);
        return;
    }

    /** b8(Ljava/util/List;)Z */
    public static int b8(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.Y0.ProtectionSettingsManagerImpl$e.e;
        o1 = api.Y0.ProtectionSettingsManagerImpl$f.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$f) o1).$init(self);
        iA1 = ((api.Y0.ProtectionSettingsManagerImpl) self).C7(value, o0, o1);
        return iA1;
    }

    /** c2()Ljava/lang/String; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    o1 = ((api.Y0.ProtectionSettingsManagerAssistant) o1).k();
                    o1 = ((api.Y0.ProtectionSettingsManagerImpl) self).A5(o1);
                    o0 = ((api.x5.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** c7(I)Z */
    public static int c7(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.ProtectionSettingsManagerImpl$j.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$j) o0).$init(self);
        value = ((api.Y0.ProtectionSettingsManagerImpl) self).s6(value, o0);
        return value;
    }

    /** d0()Z */
    public static int getLastTimeProtectionEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).d0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** d4()V */
    public static void d4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).G3(o1);
        return;
    }

    /** e2()Ljava/lang/String; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = "/preset/routes_equipment/ipv6_routes_exclusions.txt";
                    o0 = ((api.x5.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** f2()Ljava/lang/String; */
    public static Object getCertificatesCacheDir(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        o0 = ((api.E1.ProtectionSettingsStorage) o0).f2();
        return o0;
    }

    /** fa(Ljava/lang/String;)V */
    public static void setExcludedIPv6Routes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        ((api.E1.ProtectionSettingsStorage) o0).F3(arg1);
        return;
    }

    /** fb(Ljava/lang/Long;)Z */
    public static int fb(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Y0.ProtectionSettingsManagerImpl$n.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$n) o0).$init(self);
        iA1 = ((api.Y0.ProtectionSettingsManagerImpl) self).o7(value, o0);
        return iA1;
    }

    /** h1()J */
    public static long getVpnRevocationRecoveryRescheduleDelay(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).h1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    l0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** h3()J */
    public static long getVpnRevocationRecoveryDelay(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).h3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    l0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).j();
                case 3:
                    return l0;
            }
        }
    }

    /** i9()V */
    public static void i9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).A3(o1);
        return;
    }

    /** m8(Z)V */
    public static void setRemovedHtmlLogEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).E3(oA1);
        return;
    }

    /** ma(LY0/b;)V */
    public static void ma(Object self, Object protectionSettingsFromLink) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protectionSettingsFromLink";
                    api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsFromLink, o0);
                    o0 = ((api.Y0.ProtectionSettingsFromLink) protectionSettingsFromLink).a();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getProxyPort();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setProxyPort(i0);
                case 3:
                    protectionSettingsFromLink = ((api.Y0.ProtectionSettingsFromLink) protectionSettingsFromLink).b();
                    if (protectionSettingsFromLink == null) { block = 6; continue; }
                case 4:
                    protectionSettingsFromLink = ((api.Y0.ProtectionSettingsManagerImpl) self).Cb(protectionSettingsFromLink);
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRoutingMode();
                    if (o0 == protectionSettingsFromLink) { block = 6; continue; }
                case 5:
                    ((api.Y0.ProtectionSettingsManagerImpl) self).setRoutingMode(protectionSettingsFromLink);
                case 6:
                    return;
            }
        }
    }

    /** na(Ljava/util/List;)Z */
    public static int na(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.Y0.ProtectionSettingsManagerImpl$g.e;
        o1 = api.Y0.ProtectionSettingsManagerImpl$h.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$h) o1).$init(self);
        iA1 = ((api.Y0.ProtectionSettingsManagerImpl) self).C7(value, o0, o1);
        return iA1;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.e0.ProtectionSettingsImpExData.class);
        ((api.Y0.ProtectionSettingsManagerImpl) self).U0(arg1);
        return;
    }

    /** q7(I)Z */
    public static int q7(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.ProtectionSettingsManagerImpl$i.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$i) o0).$init(self);
        value = ((api.Y0.ProtectionSettingsManagerImpl) self).s6(value, o0);
        return value;
    }

    /** q8(Ljava/lang/Long;)Z */
    public static int q8(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Y0.ProtectionSettingsManagerImpl$m.$allocate();
        ((api.Y0.ProtectionSettingsManagerImpl$m) o0).$init(self);
        iA1 = ((api.Y0.ProtectionSettingsManagerImpl) self).o7(value, o0);
        return iA1;
    }

    /** ra(Z)V */
    public static void setReconfigureAutoProxyOnNetworkChange(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).x3(oA1);
        return;
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.Y0.ProtectionSettingsManager$a.a(self);
        return i0;
    }

    /** s1()Ljava/lang/String; */
    public static Object getExcludedIPv4Routes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).s1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).c2();
                case 2:
                    return o0;
            }
        }
    }

    /** s6(ILkotlin/jvm/functions/Function1;)Z */
    public static int s6(Object self, int value, Object write) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value >= 0) { block = 2; continue; }
                case 1:
                    value = 0;
                    oA1 = null;
                    return value;
                case 2:
                    oA1 = api.java.lang.Integer.valueOf(value);
                    ((api.kotlin.jvm.functions.Function1) write).invoke(oA1);
                    value = 1;
                    return value;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).K1();
        return o0;
    }

    /** u0()Z */
    public static int getReconfigureAutoProxyOnNetworkChange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).u0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** v0()Ljava/lang/String; */
    public static Object getExcludedIPv6Routes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).v0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).e2();
                case 2:
                    return o0;
            }
        }
    }

    /** v4(I)V */
    public static void setProxyPort(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).K3(oA1);
        return;
    }

    /** w0(Ljava/lang/String;)V */
    public static void setQuicBypassPackages(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        ((api.E1.ProtectionSettingsStorage) o0).w0(arg1);
        return;
    }

    /** w3()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).w3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    o0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** w6()V */
    public static void w6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).b2(o1);
        return;
    }

    /** wb(Ljava/util/List;)V */
    public static void wb(Object self, Object value) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    i1 = ((api.java.util.Collection) value).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    value = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    value = ((api.Y0.ProtectionSettingsManagerAssistant) value).c();
                case 2:
                    ((api.E1.ProtectionSettingsStorage) o0).J3(value);
                    return;
            }
        }
    }

    /** x()Ljava/util/List; */
    public static Object getPortRanges(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).x();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    o0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** x8()V */
    public static void x8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).J3(o1);
        return;
    }

    /** xb(I)V */
    public static void setTcpKeepAliveIdleTimeSeconds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).D3(oA1);
        return;
    }

    /** y0()I */
    public static int getProxyPort(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.E1.ProtectionSettingsStorage) o0).y0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistant) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** y5()V */
    public static void y5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.ProtectionSettingsStorage) o0).E3(o1);
        return;
    }

    /** yb(I)V */
    public static void setTcpKeepAliveTimeoutSeconds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.ProtectionSettingsStorage) o0).y3(oA1);
        return;
    }

    /** zb()V */
    public static void zb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT;
                    i1 = ((api.Y0.ProtectionSettingsManagerImpl) self).getRemovedHtmlLogEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.SCRIPTLETS_DEBUG;
                    i3 = ((api.Y0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o3 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.CONTENTSCRIPT_DEBUG;
                    i4 = ((api.Y0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o4 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.PAGE_DEBUG_COMMENTS;
                    o5 = ((api.Y0.ProtectionSettingsManagerImpl) self).settingsManager;
                    o5 = ((api.a1.SettingsManager) o5).getLogLevel();
                    o6 = api.com.adguard.android.storage.LogLevel.Debug;
                    if (o5 != o6) { block = 11; continue; }
                case 10:
                    o2 = o4;
                case 11:
                    o0 = new api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag[] {(api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o0, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o1, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o3, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o2};
                    o0 = api.f7.q.r(o0);
                    o1 = "Flag name";
                    o2 = "Flag value";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.f7.q.p(o1);
                    o2 = api.Y0.ProtectionSettingsManagerImpl$k.$allocate();
                    o3 = api.Y0.ProtectionSettingsManagerImpl.h;
                    ((api.Y0.ProtectionSettingsManagerImpl$k) o2).$init(o3);
                    o3 = api.Y0.ProtectionSettingsManagerImpl$l.$allocate();
                    ((api.Y0.ProtectionSettingsManagerImpl$l) o3).$init(o0);
                    api.U3.TablePrinterPackager$f.a(o1, o2, o3);
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.class;
                    o1 = api.java.util.EnumSet.noneOf(o1);
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    api.com.adguard.corelibs.CoreLibs.setDeveloperModeFlags(o1);
                    return;
            }
        }
    }
}
