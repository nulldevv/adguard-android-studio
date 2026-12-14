package com.adguard.android.storage;

/** TrialExpirationPeriod.kt */
public enum TrialExpirationPeriod implements t4.e {
    ThreeDaysBeforeExpiration(3),
    OneDayBeforeExpiration(1),
    LessThanADayBeforeExpiration(0),
    AlreadyExpired(-1);

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final com.adguard.android.storage.TrialExpirationPeriod$Companion Companion = new com.adguard.android.storage.TrialExpirationPeriod$Companion(null);
    private final int code;

    TrialExpirationPeriod(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return com.adguard.android.storage.TrialExpirationPeriod.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }
}
