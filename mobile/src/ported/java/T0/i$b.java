package T0;

/** StateInfo.kt */
public enum i$b {
    NoCause,
    ConfigurationIsNull,
    VpnConfigurationIsNull,
    UserCanceledVpnProfileCreation,
    FirmwareDoesNotSupportVpn,
    SystemRoutesNotConfigured,
    SystemVpnDialogDoesNotSupportByFirmware,
    VpnProfileNotCreatedByUnknownReason,
    VpnServiceNotCreated,
    VpnServiceNotStarted,
    VpnServiceRevoked,
    VpnProfileRemoved,
    VpnServiceNotStopped,
    VpnServiceStoppedDuringStart,
    ProxyServerNotStarted,
    DnsProxyNotStarted,
    DnsProxyIsNull,
    InappropriateRoutingMode;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final T0.i$b$a Companion = new T0.i$b$a(null);

    public static m7.a getEntries() {
        return T0.i$b.$ENTRIES;
    }
}
