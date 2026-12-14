package com.adguard.android.storage;

/** LicenseExpirationPeriod.kt */
public enum LicenseExpirationPeriod implements x5.e {
    TwoWeeksBeforeLicenseExpiration(14),
    OneDayBeforeLicenseExpiration(1),
    LessThanADayBeforeLicenseExpiration(0),
    AlreadyExpired(-1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final com.adguard.android.storage.LicenseExpirationPeriod$Companion Companion = new com.adguard.android.storage.LicenseExpirationPeriod$Companion(null);
    private final int code;

    LicenseExpirationPeriod(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return com.adguard.android.storage.LicenseExpirationPeriod.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }

    public final int getDaysBeforeExpiration() {
        return this.getCode();
    }
}
