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

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return com.adguard.android.service.vpn.b$a.$ENTRIES;
    }
}
