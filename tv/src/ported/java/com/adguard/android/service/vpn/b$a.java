package com.adguard.android.service.vpn;

/** SupportClasses.kt */
public enum b$a {
    Unknown,
    VpnRevokedBySystem,
    RestrictedUser,
    CannotCreateConnectionFilter,
    CannotCreateTunInterface,
    NativeStackFinishedUnexpectedly,
    ConfigurationNotReceived;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return com.adguard.android.service.vpn.b$a.$ENTRIES;
    }
}
