package N0;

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

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final N0.i$b$a Companion = new N0.i$b$a(null);

    public static u6.a getEntries() {
        return N0.i$b.$ENTRIES;
    }
}
