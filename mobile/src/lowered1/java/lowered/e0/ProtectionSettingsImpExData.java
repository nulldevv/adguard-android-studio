package lowered.e0;

/** ProtectionSettingsImpExData.kt (e0.a) */
public final class ProtectionSettingsImpExData {
    /** Le0/a$a; */
    public static Object x;
    /** Ljava/util/List; */
    public Object portRanges;
    /** Ljava/lang/Boolean; */
    public Object removedHtmlLogEnabled;
    /** Ljava/lang/Boolean; */
    public Object scriptletsDebuggingEnabled;
    public String excludedPackagesAndUids;
    public String excludedIPv4Routes;
    public String excludedIPv6Routes;
    /** Ljava/lang/Boolean; */
    public Object ipv6FilteringEnabled;
    /** Ljava/lang/Boolean; */
    public Object reconfigureAutoProxyOnNetworkChange;
    /** Ljava/lang/Integer; */
    public Object proxyPort;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object routingMode;
    /** Ljava/lang/Long; */
    public Object vpnRevocationRecoveryDelay;
    /** Ljava/lang/Long; */
    public Object vpnRevocationRecoveryRescheduleDelay;
    public String quicBypassPackages;
    /** Ljava/lang/Boolean; */
    public Object tcpKeepAliveProbes;
    /** Ljava/lang/Integer; */
    public Object tcpKeepAliveIdleTimeSeconds;
    /** Ljava/lang/Integer; */
    public Object tcpKeepAliveTimeoutSeconds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e0.ProtectionSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e0.ProtectionSettingsImpExData$a) o0).$init(o1);
        api.e0.ProtectionSettingsImpExData.x = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object portRanges, Object removedHtmlLogEnabled, Object scriptletsDebuggingEnabled, Object excludedPackagesAndUids, Object excludedIPv4Routes, Object excludedIPv6Routes, Object ipv6FilteringEnabled, Object reconfigureAutoProxyOnNetworkChange, Object proxyPort, Object routingMode, Object vpnRevocationRecoveryDelay, Object vpnRevocationRecoveryRescheduleDelay, Object quicBypassPackages, Object tcpKeepAliveProbes, Object tcpKeepAliveIdleTimeSeconds, Object tcpKeepAliveTimeoutSeconds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = portRanges;
        ((api.e0.ProtectionSettingsImpExData) o0).portRanges = o1;
        o1 = removedHtmlLogEnabled;
        ((api.e0.ProtectionSettingsImpExData) o0).removedHtmlLogEnabled = o1;
        o1 = scriptletsDebuggingEnabled;
        ((api.e0.ProtectionSettingsImpExData) o0).scriptletsDebuggingEnabled = o1;
        o1 = excludedPackagesAndUids;
        ((api.e0.ProtectionSettingsImpExData) o0).excludedPackagesAndUids = o1;
        o1 = excludedIPv4Routes;
        ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv4Routes = o1;
        o1 = excludedIPv6Routes;
        ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv6Routes = o1;
        o1 = ipv6FilteringEnabled;
        ((api.e0.ProtectionSettingsImpExData) o0).ipv6FilteringEnabled = o1;
        o1 = reconfigureAutoProxyOnNetworkChange;
        ((api.e0.ProtectionSettingsImpExData) o0).reconfigureAutoProxyOnNetworkChange = o1;
        o1 = proxyPort;
        ((api.e0.ProtectionSettingsImpExData) o0).proxyPort = o1;
        o1 = routingMode;
        ((api.e0.ProtectionSettingsImpExData) o0).routingMode = o1;
        o1 = vpnRevocationRecoveryDelay;
        ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryDelay = o1;
        o1 = vpnRevocationRecoveryRescheduleDelay;
        ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryRescheduleDelay = o1;
        o1 = quicBypassPackages;
        ((api.e0.ProtectionSettingsImpExData) o0).quicBypassPackages = o1;
        o1 = tcpKeepAliveProbes;
        ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveProbes = o1;
        o1 = tcpKeepAliveIdleTimeSeconds;
        ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveIdleTimeSeconds = o1;
        o1 = tcpKeepAliveTimeoutSeconds;
        ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveTimeoutSeconds = o1;
        return;
    }

    /** b(Le0/a;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)Le0/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, int arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg18;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.e0.ProtectionSettingsImpExData) o0).portRanges;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.e0.ProtectionSettingsImpExData) o0).removedHtmlLogEnabled;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.e0.ProtectionSettingsImpExData) o0).scriptletsDebuggingEnabled;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.e0.ProtectionSettingsImpExData) o0).excludedPackagesAndUids;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv4Routes;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv6Routes;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.e0.ProtectionSettingsImpExData) o0).ipv6FilteringEnabled;
                    block = 21; continue;
                case 20:
                    o8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.e0.ProtectionSettingsImpExData) o0).reconfigureAutoProxyOnNetworkChange;
                    block = 24; continue;
                case 23:
                    o9 = arg9;
                case 24:
                    i10 = i1 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = ((api.e0.ProtectionSettingsImpExData) o0).proxyPort;
                    block = 27; continue;
                case 26:
                    o10 = arg10;
                case 27:
                    i11 = i1 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.e0.ProtectionSettingsImpExData) o0).routingMode;
                    block = 30; continue;
                case 29:
                    o11 = arg11;
                case 30:
                    i12 = i1 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    o12 = ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryDelay;
                    block = 33; continue;
                case 32:
                    o12 = arg12;
                case 33:
                    i13 = i1 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    o13 = ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryRescheduleDelay;
                    block = 36; continue;
                case 35:
                    o13 = arg13;
                case 36:
                    i14 = i1 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    o14 = ((api.e0.ProtectionSettingsImpExData) o0).quicBypassPackages;
                    block = 39; continue;
                case 38:
                    o14 = arg14;
                case 39:
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveProbes;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveIdleTimeSeconds;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    o1 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveTimeoutSeconds;
                    block = 48; continue;
                case 47:
                    o1 = arg17;
                case 48:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    arg12 = o12;
                    arg13 = o13;
                    arg14 = o14;
                    arg16 = o15;
                    arg17 = o1;
                    o0 = ((api.e0.ProtectionSettingsImpExData) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17);
                    return o0;
            }
        }
    }

    /** a(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Le0/a; */
    public static Object a(Object self, Object portRanges, Object removedHtmlLogEnabled, Object scriptletsDebuggingEnabled, Object excludedPackagesAndUids, Object excludedIPv4Routes, Object excludedIPv6Routes, Object ipv6FilteringEnabled, Object reconfigureAutoProxyOnNetworkChange, Object proxyPort, Object routingMode, Object vpnRevocationRecoveryDelay, Object vpnRevocationRecoveryRescheduleDelay, Object quicBypassPackages, Object tcpKeepAliveProbes, Object tcpKeepAliveIdleTimeSeconds, Object tcpKeepAliveTimeoutSeconds) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o1 = portRanges;
        o2 = removedHtmlLogEnabled;
        o3 = scriptletsDebuggingEnabled;
        o4 = excludedPackagesAndUids;
        o5 = excludedIPv4Routes;
        o6 = excludedIPv6Routes;
        o7 = ipv6FilteringEnabled;
        o8 = reconfigureAutoProxyOnNetworkChange;
        o9 = proxyPort;
        o10 = routingMode;
        o11 = vpnRevocationRecoveryDelay;
        o12 = vpnRevocationRecoveryRescheduleDelay;
        o13 = quicBypassPackages;
        o14 = tcpKeepAliveProbes;
        o15 = tcpKeepAliveIdleTimeSeconds;
        o16 = tcpKeepAliveTimeoutSeconds;
        o17 = api.e0.ProtectionSettingsImpExData.$allocate();
        o0 = o17;
        ((api.e0.ProtectionSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }

    /** c()Ljava/lang/String; */
    public static Object getExcludedIPv4Routes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv4Routes;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getExcludedIPv6Routes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv6Routes;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getExcludedPackagesAndUids(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).excludedPackagesAndUids;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.e0.ProtectionSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.e0.ProtectionSettingsImpExData.class);
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).portRanges;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).portRanges;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).removedHtmlLogEnabled;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).removedHtmlLogEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).scriptletsDebuggingEnabled;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).scriptletsDebuggingEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedPackagesAndUids;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).excludedPackagesAndUids;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv4Routes;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).excludedIPv4Routes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv6Routes;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).excludedIPv6Routes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).ipv6FilteringEnabled;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).ipv6FilteringEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).reconfigureAutoProxyOnNetworkChange;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).reconfigureAutoProxyOnNetworkChange;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).proxyPort;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).proxyPort;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).routingMode;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).routingMode;
                    if (o1 == o3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryDelay;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).vpnRevocationRecoveryDelay;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryRescheduleDelay;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).vpnRevocationRecoveryRescheduleDelay;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).quicBypassPackages;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).quicBypassPackages;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveProbes;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).tcpKeepAliveProbes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveIdleTimeSeconds;
                    o3 = ((api.e0.ProtectionSettingsImpExData) other).tcpKeepAliveIdleTimeSeconds;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveTimeoutSeconds;
                    other = ((api.e0.ProtectionSettingsImpExData) other).tcpKeepAliveTimeoutSeconds;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getIpv6FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).ipv6FilteringEnabled;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object getPortRanges(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).portRanges;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object getProxyPort(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).proxyPort;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e0.ProtectionSettingsImpExData) self).portRanges;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).removedHtmlLogEnabled;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).scriptletsDebuggingEnabled;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).excludedPackagesAndUids;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv4Routes;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv6Routes;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).ipv6FilteringEnabled;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).reconfigureAutoProxyOnNetworkChange;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).proxyPort;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).routingMode;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryDelay;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryRescheduleDelay;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).quicBypassPackages;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveProbes;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveIdleTimeSeconds;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveTimeoutSeconds;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getQuicBypassPackages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).quicBypassPackages;
        return o0;
    }

    /** j()Ljava/lang/Boolean; */
    public static Object getReconfigureAutoProxyOnNetworkChange(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).reconfigureAutoProxyOnNetworkChange;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object getRemovedHtmlLogEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).removedHtmlLogEnabled;
        return o0;
    }

    /** l()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).routingMode;
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object getScriptletsDebuggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).scriptletsDebuggingEnabled;
        return o0;
    }

    /** n()Ljava/lang/Integer; */
    public static Object getTcpKeepAliveIdleTimeSeconds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveIdleTimeSeconds;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object getTcpKeepAliveProbes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveProbes;
        return o0;
    }

    /** p()Ljava/lang/Integer; */
    public static Object getTcpKeepAliveTimeoutSeconds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveTimeoutSeconds;
        return o0;
    }

    /** q()Ljava/lang/Long; */
    public static Object getVpnRevocationRecoveryDelay(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryDelay;
        return o0;
    }

    /** r()Ljava/lang/Long; */
    public static Object getVpnRevocationRecoveryRescheduleDelay(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryRescheduleDelay;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.L.DataKey.RemovedHtmlLogEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).removedHtmlLogEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ScriptletsDebuggingEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).scriptletsDebuggingEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ExcludedPackagesAndUids;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedPackagesAndUids;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.ExcludedIPv4Routes;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv4Routes;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.ExcludedIPv6Routes;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).excludedIPv6Routes;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.IPv6FilteringEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).ipv6FilteringEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ReconfigureAutoProxyOnNetworkChange;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).reconfigureAutoProxyOnNetworkChange;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ProxyPort;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).proxyPort;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.VpnRevocationRecoveryDelay;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryDelay;
                    ((api.c4.SerializedJsonView) view).f(o0, o1);
                    o0 = api.L.DataKey.VpnRevocationRecoveryRescheduleDelay;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).vpnRevocationRecoveryRescheduleDelay;
                    ((api.c4.SerializedJsonView) view).f(o0, o1);
                    o0 = api.L.DataKey.QuicBypassPackages;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).quicBypassPackages;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.TcpKeepAliveProbes;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveProbes;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.TcpKeepAliveIdleTimeSeconds;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveIdleTimeSeconds;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.TcpKeepAliveTimeoutSeconds;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.e0.ProtectionSettingsImpExData) self).tcpKeepAliveTimeoutSeconds;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = ((api.e0.ProtectionSettingsImpExData) self).routingMode;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.L.DataKey.RoutingMode;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = ((api.e0.ProtectionSettingsImpExData) self).portRanges;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.L.DataKey.PortRanges;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    ((api.c4.SerializedJsonView) view).p(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o0 = self;
        o1 = ((api.e0.ProtectionSettingsImpExData) o0).portRanges;
        o2 = ((api.e0.ProtectionSettingsImpExData) o0).removedHtmlLogEnabled;
        o3 = ((api.e0.ProtectionSettingsImpExData) o0).scriptletsDebuggingEnabled;
        o4 = ((api.e0.ProtectionSettingsImpExData) o0).excludedPackagesAndUids;
        o5 = ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv4Routes;
        o6 = ((api.e0.ProtectionSettingsImpExData) o0).excludedIPv6Routes;
        o7 = ((api.e0.ProtectionSettingsImpExData) o0).ipv6FilteringEnabled;
        o8 = ((api.e0.ProtectionSettingsImpExData) o0).reconfigureAutoProxyOnNetworkChange;
        o9 = ((api.e0.ProtectionSettingsImpExData) o0).proxyPort;
        o10 = ((api.e0.ProtectionSettingsImpExData) o0).routingMode;
        o11 = ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryDelay;
        o12 = ((api.e0.ProtectionSettingsImpExData) o0).vpnRevocationRecoveryRescheduleDelay;
        o13 = ((api.e0.ProtectionSettingsImpExData) o0).quicBypassPackages;
        o14 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveProbes;
        o15 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveIdleTimeSeconds;
        o16 = o15;
        o15 = ((api.e0.ProtectionSettingsImpExData) o0).tcpKeepAliveTimeoutSeconds;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o17 = o15;
        o15 = "ProtectionSettingsImpExData(portRanges=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", removedHtmlLogEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", scriptletsDebuggingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", excludedPackagesAndUids=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o4);
        o1 = ", excludedIPv4Routes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o5);
        o1 = ", excludedIPv6Routes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o6);
        o1 = ", ipv6FilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", reconfigureAutoProxyOnNetworkChange=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", proxyPort=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", routingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", vpnRevocationRecoveryDelay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", vpnRevocationRecoveryRescheduleDelay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", quicBypassPackages=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o13);
        o1 = ", tcpKeepAliveProbes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", tcpKeepAliveIdleTimeSeconds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", tcpKeepAliveTimeoutSeconds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
