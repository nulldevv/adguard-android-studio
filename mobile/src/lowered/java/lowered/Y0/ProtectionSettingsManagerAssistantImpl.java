package lowered.Y0;

/** ProtectionSettingsManagerAssistantImpl.kt (Y0.e) */
public final class ProtectionSettingsManagerAssistantImpl {
    /** Lcom/adguard/corelibs/proxy/DefaultFilteringSettings; */
    public Object defaultSettings;
    public int defaultProxyPort;
    public boolean defaultRemovedHtmlLogEnabled;
    public boolean defaultScriptletsDebuggingEnabled;
    public long defaultVpnRevocationRecoveryRescheduleDelay;
    public long defaultVpnRevocationRecoveryDelay;
    public boolean defaultIPv6FilteringEnabled;
    public boolean defaultTcpKeepAliveProbes;
    public int defaultTcpKeepAliveIdleTimeSeconds;
    public int defaultTcpKeepAliveTimeoutSeconds;
    public boolean defaultReconfigureAutoProxyOnNetworkChange;
    public boolean defaultLastTimeProtectionEnabled;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object defaultRoutingMode;
    /** Ljava/util/Map; */
    public Object problematicForExcludedRoutesFujitsuModels;
    /** Ljava/util/Map; */
    public Object extremelyProblematicForExcludedRoutesFujitsuModels;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultSettings = o0;
        i1 = 8080;
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultProxyPort = i1;
        l1 = 5000L;
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultVpnRevocationRecoveryRescheduleDelay = l1;
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultVpnRevocationRecoveryDelay = l1;
        i1 = 1;
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultIPv6FilteringEnabled = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).isKeepAliveEnabled();
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveProbes = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveIntervalSecs();
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveIdleTimeSeconds = i1;
        i0 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveTimeoutSecs();
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveTimeoutSeconds = i0;
        o0 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultRoutingMode = o0;
        o7 = "F-04H";
        o8 = "F-04K";
        o1 = "F-01J";
        o2 = "F-01K";
        o3 = "F-01L";
        o4 = "F-02H";
        o5 = "F-03H";
        o6 = "F-03K";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.f7.q.p(o0);
        o1 = "fujitsu";
        o0 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.f7.L.e(o0);
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).problematicForExcludedRoutesFujitsuModels = o0;
        o0 = "F-02K";
        o2 = "F-05J";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o2};
        o0 = api.f7.q.p(o0);
        o0 = api.e7.Tuples$t.a(o1, o0);
        o0 = api.f7.L.e(o0);
        ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).extremelyProblematicForExcludedRoutesFujitsuModels = o0;
        return;
    }

    /** a()J */
    public static long getDefaultVpnRevocationRecoveryRescheduleDelay(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultVpnRevocationRecoveryRescheduleDelay;
        return l0;
    }

    /** b()I */
    public static int getDefaultTcpKeepAliveIdleTimeSeconds(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveIdleTimeSeconds;
        return i0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.z1.PortRange.$allocate();
        i1 = 80;
        i2 = 5221;
        ((api.z1.PortRange) o0).$init(i1, i2);
        o1 = api.z1.PortRange.$allocate();
        i2 = 5299;
        i3 = 65535;
        ((api.z1.PortRange) o1).$init(i2, i3);
        o0 = new api.z1.PortRange[] {(api.z1.PortRange) o0, (api.z1.PortRange) o1};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** d()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getDefaultRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultRoutingMode;
        return o0;
    }

    /** e()Z */
    public static int getDefaultReconfigureAutoProxyOnNetworkChange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultReconfigureAutoProxyOnNetworkChange;
        return i0;
    }

    /** f()Z */
    public static int getDefaultTcpKeepAliveProbes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveProbes;
        return i0;
    }

    /** g()I */
    public static int getDefaultProxyPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultProxyPort;
        return i0;
    }

    /** h()Z */
    public static int getDefaultScriptletsDebuggingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultScriptletsDebuggingEnabled;
        return i0;
    }

    /** i()Z */
    public static int getDefaultRemovedHtmlLogEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultRemovedHtmlLogEnabled;
        return i0;
    }

    /** j()J */
    public static long getDefaultVpnRevocationRecoveryDelay(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultVpnRevocationRecoveryDelay;
        return l0;
    }

    /** k()LY0/f$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).extremelyProblematicForExcludedRoutesFujitsuModels;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).o(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Y0.ProtectionSettingsManagerImpl$c.ExtremelyProblematic;
                    block = 5; continue;
                case 2:
                    o0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).problematicForExcludedRoutesFujitsuModels;
                    i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).o(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.Y0.ProtectionSettingsManagerImpl$c.Problematic;
                    block = 5; continue;
                case 4:
                    o0 = api.Y0.ProtectionSettingsManagerImpl$c.Default;
                case 5:
                    return o0;
            }
        }
    }

    /** l()Z */
    public static int getDefaultIPv6FilteringEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultIPv6FilteringEnabled;
        return i0;
    }

    /** m()I */
    public static int getDefaultTcpKeepAliveTimeoutSeconds(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultTcpKeepAliveTimeoutSeconds;
        return i0;
    }

    /** n()Z */
    public static int getDefaultLastTimeProtectionEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.ProtectionSettingsManagerAssistantImpl) self).defaultLastTimeProtectionEnabled;
        return i0;
    }

    /** o(Ljava/util/Map;)Z */
    public static int o(Object self, Object problematicDevicesMap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    problematicDevicesMap = ((api.java.util.Map) problematicDevicesMap).entrySet();
                    problematicDevicesMap = ((api.java.util.Set) problematicDevicesMap).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) problematicDevicesMap).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) problematicDevicesMap).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o2 = api.android.os.Build.MANUFACTURER;
                    i3 = 1;
                    i1 = api.N8.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.android.os.Build.MODEL;
                    i1 = api.N8.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    return i3;
                case 7:
                    iA1 = 0;
                    problematicDevicesMap = null;
                    return iA1;
            }
        }
    }
}
